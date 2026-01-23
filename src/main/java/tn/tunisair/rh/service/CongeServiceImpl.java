package tn.tunisair.rh.service;

import org.springframework.stereotype.Service;
import tn.tunisair.rh.entity.Conge;
import tn.tunisair.rh.repository.CongeRepository;

import java.util.List; // <--- AJOUTE CETTE LIGNE

@Service
public class CongeServiceImpl implements CongeService {
    private final CongeRepository congeRepository;

    public CongeServiceImpl(CongeRepository congeRepository) {
        this.congeRepository = congeRepository;
    }

    @Override
    public Conge demanderConge(Conge conge) {
        conge.setStatut("EN_ATTENTE");
        return congeRepository.save(conge);
    }

    @Override
    public Conge validerConge(Long id, String statut) {
        Conge conge = congeRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Congé non trouvé avec l'id : " + id));
        conge.setStatut(statut);
        return congeRepository.save(conge);
    }

    @Override
    public List<Conge> mesConges(Long employeId) {
        // Pour l'instant on retourne tout, on filtrera par employeId plus tard
        return congeRepository.findAll();
    }
}