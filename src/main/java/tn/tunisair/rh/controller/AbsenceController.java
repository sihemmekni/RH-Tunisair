package tn.tunisair.rh.controller;

import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.entity.Absence;
import tn.tunisair.rh.service.AbsenceService;
import java.util.List;

@RestController
@RequestMapping("/api/absences")
@CrossOrigin("*")
public class AbsenceController {

    private final AbsenceService absenceService;

    public AbsenceController(AbsenceService absenceService) {
        this.absenceService = absenceService;
    }

    @PostMapping
    public Absence declarer(@RequestBody Absence absence) {
        return absenceService.declarerAbsence(absence);
    }

    @GetMapping("/employe/{id}")
    public List<Absence> getByEmploye(@PathVariable Long id) {
        return absenceService.listerParEmploye(id);
    }
}