package tn.tunisair.rh.service;

import tn.tunisair.rh.entity.FicheDePaie;
import java.util.List;

public interface FicheDePaieService {
    FicheDePaie genererFiche(FicheDePaie fiche);
    List<FicheDePaie> historique(Long employeId);
}