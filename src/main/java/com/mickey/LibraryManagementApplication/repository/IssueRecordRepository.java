package com.mickey.LibraryManagementApplication.repository;

import com.mickey.LibraryManagementApplication.entity.IssueRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IssueRecordRepository extends JpaRepository<IssueRecord, Long> {

}
