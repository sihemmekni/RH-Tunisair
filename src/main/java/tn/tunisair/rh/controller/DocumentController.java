package tn.tunisair.rh.controller;

import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.entity.Document;
import tn.tunisair.rh.service.DocumentService;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin("*")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping("/demander")
    public Document demander(@RequestBody Document doc) {
        return documentService.demanderDocument(doc);
    }

    @GetMapping
    public List<Document> getAllDemandes() {
        return documentService.listerDemandes();
    }
}