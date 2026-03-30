package com.gigaden.league_test.dto;

import com.gigaden.league_test.model.ClientStatus;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ClientResponseDto(Long id,
                                String fullName,
                                String gender,
                                ClientStatus status,
                                LocalDateTime createdOn,
                                LocalDateTime modifiedOn) {
}