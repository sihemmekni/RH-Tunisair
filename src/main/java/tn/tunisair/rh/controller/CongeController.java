package tn.tunisair.rh.controller;

import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.entity.Conge;
import tn.tunisair.rh.service.CongeService;
import java.util.List;

@RestController
@RequestMapping("/api/conges")
@CrossOrigin("*")
public class CongeController {

    private final CongeService congeService;

    public CongeController(CongeService congeService) {
        this.congeService = congeService;
    }

    @PostMapping("/demander")
    public Conge demander(@RequestBody Conge conge) {
        return congeService.demanderConge(conge);
    }

    @PutMapping("/valider/{id}")
    public Conge valider(@PathVariable Long id, @RequestParam String statut) {
        return congeService.validerConge(id, statut);
    }

    @GetMapping("/employe/{id}")
    public List<Conge> getMesConges(@PathVariable Long id) {
        return congeService.mesConges(id);
    }
}