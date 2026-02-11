package ru.cvrsxd.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChatRequest {
    @NotBlank(message = "Вопрос не может быть пустым")
    @Size(max = 1000, message = "Вопрос не может быть длиннее 1000 символов")
    private String question;
}

