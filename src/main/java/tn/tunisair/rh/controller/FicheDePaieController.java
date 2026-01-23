package tn.tunisair.rh.controller;

import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.entity.FicheDePaie;
import tn.tunisair.rh.service.FicheDePaieService;
import java.util.List;

@RestController
@RequestMapping("/api/fiches-paie")
@CrossOrigin("*")
public class FicheDePaieController {

    private final FicheDePaieService ficheDePaieService;

    public FicheDePaieController(FicheDePaieService ficheDePaieService) {
        this.ficheDePaieService = ficheDePaieService;
    }

    @PostMapping("/generer")
    public FicheDePaie generer(@RequestBody FicheDePaie fiche) {
        return ficheDePaieService.genererFiche(fiche);
    }

    @GetMapping("/employe/{employeId}")
    public List<FicheDePaie> getHistorique(@PathVariable Long employeId) {
        return ficheDePaieService.historique(employeId);
    }
}