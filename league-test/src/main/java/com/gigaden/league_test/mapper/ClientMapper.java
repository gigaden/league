package com.gigaden.league_test.mapper;

import com.gigaden.league_test.dto.ClientResponseDto;
import com.gigaden.league_test.model.Client;

public final class ClientMapper {
    private ClientMapper() {
    }

    /**
     * Маппим сырого клиента в респонс
     */
    public static ClientResponseDto mapClientToResponseDto(Client client) {
        return ClientResponseDto.builder()
                .id(client.getId())
                .fullName(client.getFullName())
                .gender(client.getGender())
                .status(client.getStatus())
                .createdOn(client.getCreatedOn())
                .modifiedOn(client.getModifiedOn())
                .build();
    }
}
