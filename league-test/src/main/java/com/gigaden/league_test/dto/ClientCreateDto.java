package com.gigaden.league_test.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ClientCreateDto(
        @Size(min = 3, max = 256, message = "Полное имя должно быть в диапазоне от 3 до 256 символов")
        @NotNull(message = "Полное имя должно быть указано")
        @NotBlank(message = "Поле полного имени не должно быть пустым")
        String fullName,
        @Size(min = 1, max = 1, message = "Пол должен состоять из одного символа")
        @NotNull(message = "Пол должен быть указан")
        @NotBlank(message = "Пол не должен быть пустым")
        String gender) {
}
