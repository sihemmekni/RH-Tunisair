package tn.tunisair.rh.service;

import org.springframework.stereotype.Service;
import tn.tunisair.rh.entity.FicheDePaie;
import tn.tunisair.rh.repository.FicheDePaieRepository;
import java.util.List;


@Service
public class FicheDePaieServiceImpl implements FicheDePaieService {
    private final FicheDePaieRepository ficheDePaieRepository;

    public FicheDePaieServiceImpl(FicheDePaieRepository ficheDePaieRepository) {
        this.ficheDePaieRepository = ficheDePaieRepository;
    }

    @Override
    public FicheDePaie genererFiche(FicheDePaie fiche) {
        // Logique de calcul simple
        double net = fiche.getSalaireBrut() * 0.8; // Exemple : 20% de charges
        fiche.setSalaireNet(net);
        return ficheDePaieRepository.save(fiche);
    }

    @Override
    public List<FicheDePaie> historique(Long employeId) {
        return ficheDePaieRepository.findByEmployeId(employeId);
    }
}