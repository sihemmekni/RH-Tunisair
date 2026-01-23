package tn.tunisair.rh.service;

import org.springframework.stereotype.Service;
import tn.tunisair.rh.entity.Absence;
import tn.tunisair.rh.repository.AbsenceRepository;
import java.util.List;

@Service
public class AbsenceServiceImpl implements AbsenceService {
    private final AbsenceRepository absenceRepository;

    public AbsenceServiceImpl(AbsenceRepository absenceRepository) {
        this.absenceRepository = absenceRepository;
    }

    @Override
    public Absence declarerAbsence(Absence absence) {
        return absenceRepository.save(absence);
    }

    @Override
    public List<Absence> listerParEmploye(Long employeId) {
        return absenceRepository.findAll(); // Filtrage à affiner plus tard
    }
}