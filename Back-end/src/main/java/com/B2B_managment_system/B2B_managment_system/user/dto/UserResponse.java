package com.B2B_managment_system.B2B_managment_system.user.dto;

import com.B2B_managment_system.B2B_managment_system.user.entity.User;

import java.time.Instant;

public record UserResponse(
        Long id,
        String name,
        String email,
        boolean isBuyer,
        boolean isSeller,
        Instant createdAt,
        Instant updatedAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.isBuyer(),
                user.isSeller(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
