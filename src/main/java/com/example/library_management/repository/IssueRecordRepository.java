package com.example.library_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library_management.model.IssueRecord;

public interface IssueRecordRepository extends JpaRepository<IssueRecord,Long>{

}
