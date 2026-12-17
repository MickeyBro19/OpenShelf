package com.mickey.LibraryManagementApplication.dto;

public record RegisterRequestDTO(
        String username,
        String email,
        String password
) {

}
