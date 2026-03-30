package com.gigaden.league_test.exception;

import lombok.Getter;

@Getter
public class ClientNotFoundException extends BaseException {
    private final String reason = "Запрашиваемый клиент не найден";

    public ClientNotFoundException(String message) {
        super(message);
    }
}