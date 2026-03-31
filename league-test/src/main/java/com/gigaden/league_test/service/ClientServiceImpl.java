package com.gigaden.league_test.service;

import com.gigaden.league_test.dto.ClientCreateDto;
import com.gigaden.league_test.dto.ClientResponseDto;
import com.gigaden.league_test.dto.ClientUpdateDto;
import com.gigaden.league_test.exception.ClientNotFoundException;
import com.gigaden.league_test.mapper.ClientMapper;
import com.gigaden.league_test.model.Client;
import com.gigaden.league_test.model.ClientStatus;
import com.gigaden.league_test.repository.ClientRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Основная реализация сервиса клиентов
 */
@Service
@AllArgsConstructor
@Slf4j
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    /**
     * Создаём нового клиента
     *
     * @param dto - дто для создания клиента
     * @return дто с новым клиентом
     */
    @Override
    @Transactional
    public ClientResponseDto createClient(ClientCreateDto dto) {
        Client client = Client.builder()
                .fullName(dto.fullName())
                .gender(dto.gender())
                .status(ClientStatus.ACTIVE)
                .createdOn(LocalDateTime.now())
                .modifiedOn(LocalDateTime.now())
                .build();
        ClientResponseDto response = ClientMapper.mapClientToResponseDto(clientRepository.save(client));
        log.info("Создан клиент с id {}", response.id());

        return response;
    }

    /**
     * Метод получает всех клиентов
     *
     * @param page - количество страниц
     * @param size = размер страницы
     */
    @Override
    @Transactional(readOnly = true)
    public Page<ClientResponseDto> getAllClients(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Client> clientPage = clientRepository.findAll(pageable);
        List<ClientResponseDto> result = clientPage.getContent().stream()
                .map(ClientMapper::mapClientToResponseDto).toList();
        Page<ClientResponseDto> response = new PageImpl<>(
                result,
                clientPage.getPageable(),
                clientPage.getTotalElements()
        );
        log.info("Получили список всех клиентов в размере {}", result.size());

        return response;
    }

    /**
     * Метод ищет клиента по id
     *
     * @param id - id клиента
     * @return - дто клиента
     * @throws ClientNotFoundException в случае если клиент не найден
     */
    @Override
    @Transactional(readOnly = true)
    public ClientResponseDto getClientById(Long id) {
        Client client = getClientOrThrow(id);
        ClientResponseDto response = ClientMapper.mapClientToResponseDto(client);
        log.info("Получили клиента с id {}", id);

        return response;
    }

    /**
     * Метод обновляет клиента
     *
     * @param id        - id клиента, которого нужно обновить
     * @param updateDto - дто с новыми полями
     */
    @Override
    @Transactional
    public ClientResponseDto updateClientById(Long id, ClientUpdateDto updateDto) {
        Client oldClient = getClientOrThrow(id);
        updateClientFields(oldClient, updateDto);
        clientRepository.save(oldClient);

        ClientResponseDto response = ClientMapper.mapClientToResponseDto(oldClient);
        log.info("Клиент с id {} обновлён", id);

        return response;
    }

    /**
     * Удаляем клиента по id
     *
     * @param id - id клиента
     * @throws ClientNotFoundException - в случае, если клиент не найден
     */
    @Override
    @Transactional
    public void deleteClientById(Long id) {
        Client client = getClientOrThrow(id);
        clientRepository.delete(client);

        log.info("Удалили клиента с id = {}", id);
    }

    /**
     * Обновляем поля клиента
     *
     * @param oldClient - исходный клиент
     * @param updateDto - дто с новыми полями
     */
    private void updateClientFields(Client oldClient, ClientUpdateDto updateDto) {
        if (updateDto.fullName() != null) {
            oldClient.setFullName(updateDto.fullName());
        }
        if (updateDto.gender() != null) {
            oldClient.setGender(updateDto.gender());
        }
        if (updateDto.status() != null) {
            oldClient.setStatus(updateDto.status());
        }
        oldClient.setModifiedOn(LocalDateTime.now());
    }

    /**
     * Получает клиента из бд по id
     *
     * @param id - id клиента
     */
    private Client getClientOrThrow(Long id) {
        return clientRepository.findById(id).orElseThrow(() -> {
            log.error("Клиент с id {} не найден", id);
            return new ClientNotFoundException(String.format("Клиент с id = %d не существует", id));
        });
    }
}
