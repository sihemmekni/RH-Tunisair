package tn.tunisair.rh.service;

import tn.tunisair.rh.entity.Pointage;
import java.util.List;

public interface PointageService {
    Pointage enregistrerArrivee(Long employeId);
    Pointage enregistrerDepart(Long pointageId);
    List<Pointage> listerPointagesParEmploye(Long employeId);
}