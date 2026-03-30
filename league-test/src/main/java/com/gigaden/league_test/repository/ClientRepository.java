package com.gigaden.league_test.repository;

import com.gigaden.league_test.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Репозиторий для работы с клиентами
 * */
public interface ClientRepository extends JpaRepository<Client, Long> {
}
