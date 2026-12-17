package com.mickey.LibraryManagementApplication.dto;

import com.mickey.LibraryManagementApplication.entity.Role;

public record LoginResponseDTO (
        String token,
        String username,
        Role role
) {
}
