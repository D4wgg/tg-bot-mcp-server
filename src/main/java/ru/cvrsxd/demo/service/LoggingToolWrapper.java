package ru.cvrsxd.demo.service;

import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

@Slf4j
public class LoggingToolWrapper {

    public static <T> T execute(String toolName, Supplier<T> call) {
        try {
            T result = call.get();
            log.info("Tool {} response: {}", toolName, result);
            return result;
        } catch (Exception e) {
            log.error("Tool {} failed", toolName, e);
            throw e;
        }
    }
}