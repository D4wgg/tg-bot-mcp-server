package ru.cvrsxd.demo.mcp;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import ru.cvrsxd.demo.dto.ViewOrderDto;
import ru.cvrsxd.demo.dto.WorkspaceOrderViewResponse;
import ru.cvrsxd.demo.service.ExternalAppClient;
import ru.cvrsxd.demo.service.LoggingToolWrapper;

import java.util.List;

/**
 * MCP tools для обращения к внешнему REST-приложению.
 * Эти методы будут доступны агенту как инструменты.
 */
@Component
@RequiredArgsConstructor
public class ExternalAppTools {

    private final ExternalAppClient externalAppClient;

    @Tool(name = "getCurrentOrders", description = "Получить текущие бронирования (текущая дата меньше конечной даты бронирования и больше начальной")
    public List<ViewOrderDto> getCurrentOrders() {
        return LoggingToolWrapper.execute("getCurrentOrders", externalAppClient::getCurrentOrders);
    }

    @Tool(name = "getCompletedOrders", description = "Получить прошедшие бронирования (дата окончания бронирования < текущей даты)")
    public List<ViewOrderDto> getCompletedOrders() {
        return LoggingToolWrapper.execute("getCompletedOrders", externalAppClient::getCompletedOrders);
    }

    @Tool(name = "getAllOrders", description = "Получить бронирования за всё время")
    public List<ViewOrderDto> getAllOrders() {
        return LoggingToolWrapper.execute("getAllOrders", externalAppClient::getAllOrders);
    }

    @Tool(name = "getOrdersByDate", description = "Получить бронирования за определенную дату. " +
            "ВАЖНО: параметр date должен быть строго в формате dd.MM.yyyy (например, 25.12.2024). " +
            "Если пользователь спрашивает про относительную дату (завтра, сегодня, вчера, через N дней), " +
            "ты должен сам вычислить конкретную дату и преобразовать её в формат dd.MM.yyyy перед вызовом этого инструмента. " +
            "Примеры: 'завтра' -> вычисли сегодняшнюю дату + 1 день -> '25.12.2024', " +
            "'сегодня' -> вычисли сегодняшнюю дату -> '24.12.2024', " +
            "'через 3 дня' -> вычисли сегодняшнюю дату + 3 дня -> '27.12.2024'. " +
            "Всегда передавай дату в формате dd.MM.yyyy, никаких других форматов!")
    public WorkspaceOrderViewResponse getOrdersByDate(String date) {
        return LoggingToolWrapper.execute("getOrdersByDate", () -> externalAppClient.getOrdersByDate(date));
    }

}
