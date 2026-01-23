package tn.tunisair.rh.service;

import tn.tunisair.rh.entity.Document;
import java.util.List;

public interface DocumentService {
    Document demanderDocument(Document doc);
    List<Document> listerDemandes();
}