package tn.tunisair.rh.controller;

import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.entity.Employe;
import tn.tunisair.rh.repository.EmployeRepository;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    private final EmployeRepository employeRepository;

    public EmployeController(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @GetMapping
    public List<Employe> getAll() {
        return employeRepository.findAll();
    }

    @PostMapping
    public Employe create(@RequestBody Employe employe) {
        return employeRepository.save(employe);
    }
}
