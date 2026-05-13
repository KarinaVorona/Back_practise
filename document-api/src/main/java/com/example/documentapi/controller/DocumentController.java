package com.example.documentapi.controller;

import com.example.documentapi.entity.Document;
import com.example.documentapi.service.DocumentService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    // 4.1 Створити документ
    @PostMapping
    public Document createDocument(@RequestBody Document document) {
        return documentService.createDocument(document);
    }

    // 4.2 Оновити документ
    @PutMapping("/{id}")
    public Document updateDocument(
            @PathVariable Long id,
            @RequestBody Document document
    ) {
        return documentService.updateDocument(id, document);
    }

    // 4.3 Видалити документ
    @DeleteMapping("/{id}")
    public void deleteDocument(@PathVariable Long id) {
        documentService.deleteDocument(id);
    }

    // 4.4 Документи користувача
    @GetMapping("/user/{username}")
    public List<Document> getDocumentsByUsername(
            @PathVariable String username
    ) {
        return documentService.getDocumentsByUsername(username);
    }

    // 4.5 Підписані документи
    @GetMapping("/signed/{username}")
    public List<Document> getSignedDocuments(
            @PathVariable String username
    ) {
        return documentService.getSignedDocuments(username);
    }

    // 4.5 Непідписані документи
    @GetMapping("/unsigned/{username}")
    public List<Document> getUnsignedDocuments(
            @PathVariable String username
    ) {
        return documentService.getUnsignedDocuments(username);
    }

    // 4.6 Документи між датами
    @GetMapping("/between")
    public List<Document> getDocumentsBetweenDates(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ) {
        return documentService.getDocumentsBetweenDates(from, to);
    }
}