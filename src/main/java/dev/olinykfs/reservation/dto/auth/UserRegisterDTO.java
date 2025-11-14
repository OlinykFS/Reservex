package dev.olinykfs.reservation.dto.auth;

public record UserRegisterDTO(
        String firstName,
        String lastName,
        String phoneNumber,
        String email,
        String password
) {}
