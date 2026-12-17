package com.mickey.LibraryManagementApplication.repository;

import com.mickey.LibraryManagementApplication.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
    boolean existsByTitleIgnoreCase(String title);
}
