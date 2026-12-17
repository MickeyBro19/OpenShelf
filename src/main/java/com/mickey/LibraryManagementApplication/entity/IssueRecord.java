package com.mickey.LibraryManagementApplication.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "issue_records")
public class IssueRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean isReturned;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    @PrePersist
    private void onIssue() {
        this.issueDate = issueDate == null ? LocalDate.now() : issueDate;
        this.dueDate = dueDate == null ? this.issueDate.plusDays(14) : dueDate;
        this.isReturned = returnDate != null;
    }

    @PreUpdate
    private void onUpdate() {
        this.dueDate = issueDate != null && this.dueDate == null ? this.issueDate.plusDays(14) : dueDate;
        this.isReturned = returnDate != null;
    }
}
