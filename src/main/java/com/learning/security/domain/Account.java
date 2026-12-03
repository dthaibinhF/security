package com.learning.security.domain;

import org.jspecify.annotations.NonNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Table("account")
public record Account(
        @Id
        @NonNull
        UUID id,
        @NonNull
        String username,
        @NonNull
        String password,
        String email,
        @NonNull
        String firstName,
        String lastName,
        @NonNull
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime deletedAt
) {

}
