package ru.cvrsxd.demo.context;

/**
 * Контекст для хранения userId текущего пользователя Telegram в потоке выполнения.
 * Используется для передачи идентификатора пользователя в заголовках запросов к бэкенду.
 */
public class UserContext {
    private static final ThreadLocal<Long> USER_ID = new ThreadLocal<>();

    public static void setUserId(Long userId) {
        USER_ID.set(userId);
    }

    public static Long getUserId() {
        return USER_ID.get();
    }

    public static void clear() {
        USER_ID.remove();
    }
}



