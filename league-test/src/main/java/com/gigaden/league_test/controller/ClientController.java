package com.gigaden.league_test.controller;

import com.gigaden.league_test.dto.ClientCreateDto;
import com.gigaden.league_test.dto.ClientResponseDto;
import com.gigaden.league_test.dto.ClientUpdateDto;
import com.gigaden.league_test.service.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер обрабатывает основные эндпоинты юзеров
 */
@RestController
@RequestMapping("api/clients")
@AllArgsConstructor
@Slf4j
@Tag(name = "Клиенты", description = "Контроллер для управления клиентами")
public class ClientController {

    private final ClientService clientService;

    /**
     * Создаём нового клиента
     */
    @PostMapping
    @Operation(summary = "Добавление клиента", description = "Добавление нового клиента в БД")
    public ResponseEntity<ClientResponseDto> createClient(@Valid @RequestBody ClientCreateDto dto) {
        log.info("Сохраняем клиента {}", dto);
        ClientResponseDto response = clientService.createClient(dto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Получаем всех клиентов
     */
    @GetMapping
    @Operation(summary = "Получение клиентов", description = "Получение клиентов из БД с пагинацией")
    public ResponseEntity<Page<ClientResponseDto>> getAllClients(@RequestParam(defaultValue = "0")
                                                                 @PositiveOrZero(message = "Значение страницы должно быть >= 0") int page,
                                                                 @RequestParam(defaultValue = "10")
                                                                 @PositiveOrZero(message = "Размер должен быт больше нуля") int size) {
        log.info("Получаем всех клиентов");
        Page<ClientResponseDto> response = clientService.getAllClients(page, size);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * Получаем клиента по id
     */
    @GetMapping("/{id}")
    @Operation(summary = "Получение клиента", description = "Получение клиента из БД по его id")
    public ResponseEntity<ClientResponseDto> getClientById(@PathVariable Long id) {
        log.info("Получаем клиента с id {}", id);
        ClientResponseDto response = clientService.getClientById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * Обновляем клиента
     */
    @PutMapping("/{id}")
    @Operation(summary = "Обновление клиента", description = "Обновление существующего клиента новыми данными")
    public ResponseEntity<ClientResponseDto> updateClient(@PathVariable Long id,
                                                          @Valid @RequestBody ClientUpdateDto updateDto) {
        log.info("Обновляем клиента с id {}", id);
        ClientResponseDto response = clientService.updateClientById(id, updateDto);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * Удаляем клиента по id
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Удаление клиента", description = "Удаление клиента из БД по его id")
    public ResponseEntity<String> deleteClient(@PathVariable Long id) {
        log.info("Удаляем клиента с id {}", id);
        clientService.deleteClientById(id);

        return new ResponseEntity<>(String.format("Клиент с id = %d удалён", id), HttpStatus.OK);
    }

}
