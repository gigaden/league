package com.gigaden.league_test.service;

import com.gigaden.league_test.dto.ClientCreateDto;
import com.gigaden.league_test.dto.ClientUpdateDto;
import com.gigaden.league_test.exception.ClientNotFoundException;
import com.gigaden.league_test.model.Client;
import com.gigaden.league_test.model.ClientStatus;
import com.gigaden.league_test.model.Gender;
import com.gigaden.league_test.repository.ClientRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тесты сервиса клиентов")
class ClientServiceImplTest {

    @Mock
    private ClientRepository repository;

    @InjectMocks
    private ClientServiceImpl service;

    private Client buildClient() {
        return Client.builder()
                .id(1L)
                .fullName("full name")
                .gender(Gender.M)
                .status(ClientStatus.ACTIVE)
                .createdOn(LocalDateTime.now())
                .modifiedOn(LocalDateTime.now())
                .build();
    }

    @Test
    @DisplayName("Тесты создания нового клиента")
    void createClient_success() {
        ClientCreateDto dto = new ClientCreateDto("full name", Gender.M);

        when(repository.save(any())).thenReturn(buildClient());

        var result = service.createClient(dto);

        assertNotNull(result);
        assertEquals("full name", result.fullName());
        verify(repository).save(any());
    }

    @Test
    @DisplayName("Тесты получения клиентов")
    void getAllClients_success() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Client> page = new PageImpl<>(List.of(buildClient()));

        when(repository.findAll(pageable)).thenReturn(page);

        var result = service.getAllClients(0, 10);

        assertEquals(1, result.getTotalElements());
        verify(repository).findAll(pageable);
    }

    @Test
    @DisplayName("Тест получения клиента по id")
    void getClientById_success() {
        when(repository.findById(1L)).thenReturn(Optional.of(buildClient()));

        var result = service.getClientById(1L);

        assertEquals(1L, result.id());
    }

    @Test
    @DisplayName("Клиент по id не найден")
    void getClientById_notFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ClientNotFoundException.class,
                () -> service.getClientById(1L));
    }

    @Test
    @DisplayName("Тест обновления клиента")
    void updateClient_success() {
        Client client = buildClient();

        ClientUpdateDto dto = new ClientUpdateDto("full name", Gender.F, ClientStatus.INACTIVE);

        when(repository.findById(1L)).thenReturn(Optional.of(client));
        when(repository.save(any())).thenReturn(client);

        var result = service.updateClientById(1L, dto);

        assertEquals("full name", result.fullName());
        assertEquals(Gender.F, result.gender());
        assertEquals(ClientStatus.INACTIVE, result.status());

        verify(repository).save(client);
    }

    @Test
    @DisplayName("При обновлении клиент не найден")
    void updateClient_notFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        ClientUpdateDto dto = new ClientUpdateDto("full name", Gender.F, ClientStatus.INACTIVE);

        assertThrows(ClientNotFoundException.class,
                () -> service.updateClientById(1L, dto));
    }

    @Test
    @DisplayName("Тест удаления клиента")
    void deleteClient_success() {
        Client client = buildClient();

        when(repository.findById(1L)).thenReturn(Optional.of(client));

        service.deleteClientById(1L);

        verify(repository).delete(client);
    }

    @Test
    @DisplayName("При удалении клиент не найден")
    void deleteClient_notFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ClientNotFoundException.class,
                () -> service.deleteClientById(1L));
    }
}