package com.example.documentapi.service;

import com.example.documentapi.entity.Document;
import com.example.documentapi.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public Document createDocument(Document document) {
        return documentRepository.save(document);
    }

    public Document updateDocument(Long id, Document updatedDocument) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        document.setTitle(updatedDocument.getTitle());
        document.setDocumentType(updatedDocument.getDocumentType());
        document.setBody(updatedDocument.getBody());
        document.setCreatedDate(updatedDocument.getCreatedDate());
        document.setSignedDate(updatedDocument.getSignedDate());
        document.setUsername(updatedDocument.getUsername());

        return documentRepository.save(document);
    }

    public void deleteDocument(Long id) {
        documentRepository.deleteById(id);
    }

    public List<Document> getDocumentsByUsername(String username) {
        return documentRepository.findByUsername(username);
    }

    public List<Document> getSignedDocuments(String username) {
        return documentRepository.findByUsernameAndSignedDateIsNotNull(username);
    }

    public List<Document> getUnsignedDocuments(String username) {
        return documentRepository.findByUsernameAndSignedDateIsNull(username);
    }

    public List<Document> getDocumentsBetweenDates(LocalDate from, LocalDate to) {
        return documentRepository.findByCreatedDateBetween(from, to);
    }
}