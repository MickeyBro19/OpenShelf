package com.mickey.LibraryManagementApplication.controller;


import com.mickey.LibraryManagementApplication.service.IssueRecordService;
import com.mickey.LibraryManagementApplication.entity.IssueRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/issuerecords")
@RequiredArgsConstructor
public class IssueRecordController {
    private final IssueRecordService issueRecordService;

    @PostMapping("/issue/{bookId}")
    public ResponseEntity<IssueRecord>  issueTheBook(@PathVariable Long bookId){
        return ResponseEntity.ok(issueRecordService.issueTheBook(bookId));

    }

    @PostMapping("/return/{issueRecordId}")
    public ResponseEntity<IssueRecord>  returnTheBook(@PathVariable Long issueRecordId){
        return ResponseEntity.ok(issueRecordService.returnTheBook(issueRecordId));

    }


}
