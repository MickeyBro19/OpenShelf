package com.mickey.LibraryManagementApplication.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private UUID isbn;

    @Column(nullable = false)
    private Double quantity;

    @Column(nullable = false, name = "available")
    private boolean isAvailable;

    @PrePersist
    @PreUpdate
    private void checkAvailable() {
        this.isAvailable = this.quantity > 0;
    }
}
