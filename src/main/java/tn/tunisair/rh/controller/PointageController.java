package tn.tunisair.rh.controller;

import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.entity.Pointage;
import tn.tunisair.rh.service.PointageService;
import java.util.List;

@RestController
@RequestMapping("/api/pointages")
@CrossOrigin("*")
public class PointageController {

    private final PointageService pointageService;

    public PointageController(PointageService pointageService) {
        this.pointageService = pointageService;
    }

    @PostMapping("/arrivee/{employeId}")
    public Pointage marquerArrivee(@PathVariable Long employeId) {
        return pointageService.enregistrerArrivee(employeId);
    }

    @PutMapping("/depart/{pointageId}")
    public Pointage marquerDepart(@PathVariable Long pointageId) {
        return pointageService.enregistrerDepart(pointageId);
    }

    @GetMapping("/employe/{employeId}")
    public List<Pointage> getHistorique(@PathVariable Long employeId) {
        return pointageService.listerPointagesParEmploye(employeId);
    }
}