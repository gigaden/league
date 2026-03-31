package com.gigaden.league_test.dto;

import com.gigaden.league_test.model.ClientStatus;
import com.gigaden.league_test.model.Gender;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ClientResponseDto(Long id,
                                String fullName,
                                Gender gender,
                                ClientStatus status,
                                LocalDateTime createdOn,
                                LocalDateTime modifiedOn) {
}