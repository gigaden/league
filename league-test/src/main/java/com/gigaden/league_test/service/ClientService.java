package com.gigaden.league_test.service;

import com.gigaden.league_test.dto.ClientCreateDto;
import com.gigaden.league_test.dto.ClientResponseDto;
import com.gigaden.league_test.dto.ClientUpdateDto;
import org.springframework.data.domain.Page;

import java.util.Collection;

/**
 * Интерфейс для сервиса клиентов
 * */
public interface ClientService {
    ClientResponseDto createClient(ClientCreateDto dto);
    Page<ClientResponseDto> getAllClients(int page, int size);
    ClientResponseDto getClientById(Long id);
    ClientResponseDto updateClientById(Long id, ClientUpdateDto updateDto);
    void deleteClientById(Long id);
}
