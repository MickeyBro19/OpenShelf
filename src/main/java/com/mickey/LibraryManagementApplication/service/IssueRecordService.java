package com.mickey.LibraryManagementApplication.service;

import com.mickey.LibraryManagementApplication.repository.BookRepository;
import com.mickey.LibraryManagementApplication.repository.IssueRecordRepository;
import com.mickey.LibraryManagementApplication.repository.UserRepository;
import com.mickey.LibraryManagementApplication.entity.Book;
import com.mickey.LibraryManagementApplication.entity.IssueRecord;
import com.mickey.LibraryManagementApplication.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class IssueRecordService {
    private final IssueRecordRepository issueRecordRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final BookService bookService;

    @Transactional
    public IssueRecord issueTheBook(Long bookId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));
        if (! book.isAvailable()) {
            throw new RuntimeException("Book is not available");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication != null ? authentication.getName() : null;
        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        IssueRecord issueRecord = new IssueRecord();
        issueRecord.setBook(book);
        issueRecord.setUser(user);
        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);
        return issueRecordRepository.save(issueRecord);
    }

    @Transactional
    public IssueRecord returnTheBook(Long issueRecordId) {
        IssueRecord issueRecord = issueRecordRepository.findById(issueRecordId).orElseThrow(() -> new RuntimeException("IssueRecord not found"));
        if (issueRecord.isReturned()) throw new RuntimeException("Book already returned");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication != null ? authentication.getName() : null;
        if(!issueRecord.getUser().getUsername().equals(username)) throw  new RuntimeException("Username invalid");
        Book book = bookRepository.findById(issueRecord.getBook().getId()).orElseThrow(() -> new RuntimeException("Book not found"));
        book.setQuantity(book.getQuantity() + 1);
        bookRepository.save(book);
        issueRecord.setReturnDate(LocalDate.now());
        return issueRecordRepository.save(issueRecord);
    }
}
