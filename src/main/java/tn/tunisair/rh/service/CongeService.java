package tn.tunisair.rh.service;

import tn.tunisair.rh.entity.Conge;
import java.util.List;

public interface CongeService {
    Conge demanderConge(Conge conge);
    Conge validerConge(Long id, String statut); // Approuvé ou Refusé
    List<Conge> mesConges(Long employeId);
}