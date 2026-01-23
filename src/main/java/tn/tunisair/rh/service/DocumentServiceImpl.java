package tn.tunisair.rh.service;

import org.springframework.stereotype.Service;
import tn.tunisair.rh.entity.Document;
import tn.tunisair.rh.repository.DocumentRepository;
import java.util.List;

@Service
public class DocumentServiceImpl implements DocumentService {
    private final DocumentRepository documentRepository;

    public DocumentServiceImpl(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    @Override
    public Document demanderDocument(Document doc) {
        doc.setStatut("EN_COURS");
        return documentRepository.save(doc);
    }

    @Override
    public List<Document> listerDemandes() {
        return documentRepository.findAll();
    }
}