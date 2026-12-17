package com.mickey.LibraryManagementApplication.service;

import com.mickey.LibraryManagementApplication.dto.BookRequestDTO;
import com.mickey.LibraryManagementApplication.dto.BookResponseDTO;
import com.mickey.LibraryManagementApplication.repository.BookRepository;
import com.mickey.LibraryManagementApplication.entity.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    private BookResponseDTO toMapper(Book book) {
        return new BookResponseDTO(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn(), book.getQuantity(), book.isAvailable());
    }

    @Transactional(readOnly = true)
    public List<BookResponseDTO> getAllBooks() {
        return bookRepository.findAll().stream().map(this :: toMapper).toList();
    }

    @Transactional(readOnly = true)
    public BookResponseDTO getBookById(Long id) {
        return bookRepository.findById(id).map(this :: toMapper).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    @Transactional
    public BookResponseDTO createBook(BookRequestDTO bookRequestDTO) {
        if (bookRepository.existsByTitleIgnoreCase(bookRequestDTO.title().trim()))
            throw new RuntimeException("Book title already exists");
        Book book = new Book();
        book.setTitle(bookRequestDTO.title().trim());
        book.setAuthor(bookRequestDTO.author().trim());
        book.setIsbn(UUID.randomUUID());
        book.setQuantity(bookRequestDTO.quantity());
        return toMapper(bookRepository.save(book));
    }

    @Transactional
    public BookResponseDTO updateBook(Long id, BookRequestDTO bookRequestDTO) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        book.setTitle(bookRequestDTO.title().trim());
        book.setAuthor(bookRequestDTO.author().trim());
        book.setQuantity(bookRequestDTO.quantity());
        return toMapper(bookRepository.save(book));
    }

    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        bookRepository.delete(book);
    }
}
