package com.example.documentapi.repository;

import com.example.documentapi.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByUsername(String username);

    List<Document> findByUsernameAndSignedDateIsNotNull(String username);

    List<Document> findByUsernameAndSignedDateIsNull(String username);

    List<Document> findByCreatedDateBetween(LocalDate from, LocalDate to);
}