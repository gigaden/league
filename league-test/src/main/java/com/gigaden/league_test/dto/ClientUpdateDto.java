package com.gigaden.league_test.dto;

import com.gigaden.league_test.model.ClientStatus;
import com.gigaden.league_test.model.Gender;
import jakarta.validation.constraints.Size;

public record ClientUpdateDto(
        @Size(min = 3, max = 256, message = "Полное имя должно быть в диапазоне от 3 до 256 символов")
        String fullName,

        Gender gender,

        ClientStatus status) {
}
