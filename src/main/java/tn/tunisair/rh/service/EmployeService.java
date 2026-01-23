package tn.tunisair.rh.service;

import tn.tunisair.rh.entity.Employe;
import java.util.List;

public interface EmployeService {
    Employe ajouterEmploye(Employe employe);
    List<Employe> recupererTousLesEmployes();
    Employe modifierEmploye(Long id, Employe employeDetails);
    void supprimerEmploye(Long id);
    Employe recupererParId(Long id);
}