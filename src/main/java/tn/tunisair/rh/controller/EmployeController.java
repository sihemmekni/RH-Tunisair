package tn.tunisair.rh.controller;

import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.entity.Employe;
import tn.tunisair.rh.service.EmployeService; // On importe le Service, plus le Repo

import java.util.List;

@RestController
@RequestMapping("/api/employes")
@CrossOrigin("*")
public class EmployeController {

    // On utilise le Service ici
    private final EmployeService employeService;

    public EmployeController(EmployeService employeService) {
        this.employeService = employeService;
    }

    @GetMapping
    public List<Employe> getAll() {
        // Le controller demande au service, qui demande au repo
        return employeService.recupererTousLesEmployes();
    }

    @PostMapping
    public Employe create(@RequestBody Employe employe) {
        return employeService.ajouterEmploye(employe);
    }
}