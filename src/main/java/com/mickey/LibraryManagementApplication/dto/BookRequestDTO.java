package com.mickey.LibraryManagementApplication.dto;

import java.util.UUID;

public record BookRequestDTO(String title, String author, Double quantity) {
}
