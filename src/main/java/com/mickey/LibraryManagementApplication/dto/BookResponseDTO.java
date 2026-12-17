package com.mickey.LibraryManagementApplication.dto;

import java.util.UUID;

public record BookResponseDTO(Long id, String title, String author, UUID isbn, Double quantity, boolean isAvailable) {
}
