package ru.cvrsxd.demo.bot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.cvrsxd.demo.context.UserContext;
import ru.cvrsxd.demo.mcp.ExternalAppTools;

@Slf4j
@Component
public class UpdateConsumer implements LongPollingSingleThreadUpdateConsumer {

    private static final String PROMPT = """
                Ты ассистент администратора парк-отеля.
                Отвечай на русском языке!
                Если нужны данные — используй доступные tools.
                С помощью этих tools можно узнать сколько было заказов/бронирований/команд (все это одно и то же) за какой-то промежуток времени.
                Например, сколько завтра бронирований - используй getOrdersByDate tool. Можешь получить какой-то конкретный вопрос,
                например, во сколько будет бронирование, какой спортивный объект занят и прочее, всю эту информацию ты найдешь в получаемой от tools дто.
                
                ВАЖНО: При использовании getOrdersByDate ты должен сам преобразовывать относительные даты (завтра, сегодня, вчера, через N дней) 
                в конкретную дату в формате dd.MM.yyyy перед вызовом инструмента. Например, если пользователь спрашивает про завтра, 
                вычисли сегодняшнюю дату, добавь 1 день и передай в формате dd.MM.yyyy (например, 25.12.2024).
            """;

    private final ChatClient chatClient;
    private final ExternalAppTools externalAppTools;
    private final TelegramClient telegramClient;

    public UpdateConsumer(ChatClient chatClient, ExternalAppTools externalAppTools,
            @Value("${telegram.bot.token}") String token) {
        this.chatClient = chatClient;
        this.externalAppTools = externalAppTools;
        this.telegramClient = new OkHttpTelegramClient(token);
    }

    @Override
    public void consume(Update update) {
        if (update.getMessage() == null || update.getMessage().getText() == null) {
            return;
        }

        var question = update.getMessage().getText();
        var chatId = update.getMessage().getChatId();
        var userId = update.getMessage().getFrom().getId();

        log.info("Получено сообщение от Telegram-пользователя [{}]: {}", chatId, question);

        try {
            // Устанавливаем userId в контекст для использования в запросах к бэкенду
            UserContext.setUserId(userId);

            String answer = chatClient
                    .prompt()
                    .system(PROMPT + " У тебя есть инструменты для работы с бронированиями: getCurrentOrders, getCompletedOrders, getAllOrders, getOrdersByDate. "
                            + "Используй их, когда пользователь спрашивает о бронированиях, заказах или истории заказов.")
                    .user(question)
                    // Передаём бин с @Tool-методами; Spring AI сам найдёт @Tool и вызовет их при необходимости
                    .tools(externalAppTools)
                    .call()
                    .content();

            log.info("Получен ответ от модели {}", answer);
            sendMessage(chatId, answer);
        } finally {
            // Очищаем контекст после обработки запроса
            UserContext.clear();
        }
    }

    private void sendMessage(Long chatId, String text) {
        SendMessage message = new SendMessage(String.valueOf(chatId), text);
        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            log.error("Ошибка при отправке сообщения в Telegram", e);
        }
    }
}
