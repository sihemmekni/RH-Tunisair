package tn.tunisair.rh.service;

import tn.tunisair.rh.entity.Absence;
import java.util.List;

public interface AbsenceService {
    Absence declarerAbsence(Absence absence);
    List<Absence> listerParEmploye(Long employeId);
}