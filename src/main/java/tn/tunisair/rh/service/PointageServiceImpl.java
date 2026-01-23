package tn.tunisair.rh.service;

import org.springframework.stereotype.Service;
import tn.tunisair.rh.entity.Pointage;
import tn.tunisair.rh.repository.PointageRepository;
import tn.tunisair.rh.repository.EmployeRepository;
import java.time.LocalTime;
import java.time.LocalDate;
import java.util.List;

@Service
public class PointageServiceImpl implements PointageService {
    private final PointageRepository pointageRepository;
    private final EmployeRepository employeRepository;

    public PointageServiceImpl(PointageRepository pointageRepository, EmployeRepository employeRepository) {
        this.pointageRepository = pointageRepository;
        this.employeRepository = employeRepository;
    }

    @Override
    public Pointage enregistrerArrivee(Long employeId) {
        Pointage pointage = new Pointage();
        pointage.setEmploye(employeRepository.findById(employeId).orElse(null));
        pointage.setDate(LocalDate.now());
        pointage.setHeureArrivee(LocalTime.now());

        // Logique Tunisair : Heure limite 08:00
        if (pointage.getHeureArrivee().isAfter(LocalTime.of(8, 0))) {
            pointage.setStatut("RETARD");
        } else {
            pointage.setStatut("PRESENT");
        }
        return pointageRepository.save(pointage);
    }

    @Override
    public Pointage enregistrerDepart(Long pointageId) {
        Pointage pointage = pointageRepository.findById(pointageId).orElseThrow();
        pointage.setHeureDepart(LocalTime.now());
        return pointageRepository.save(pointage);
    }

    @Override
    public List<Pointage> listerPointagesParEmploye(Long employeId) {
        return pointageRepository.findByEmployeId(employeId);
    }
}