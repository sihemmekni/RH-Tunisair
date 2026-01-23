package tn.tunisair.rh.service;

import org.springframework.stereotype.Service;
import tn.tunisair.rh.entity.Employe;
import tn.tunisair.rh.repository.EmployeRepository;
import java.util.List;

@Service
public class EmployeServiceImpl implements EmployeService {

    private final EmployeRepository employeRepository;

    // Injection du repository par constructeur
    public EmployeServiceImpl(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @Override
    public Employe ajouterEmploye(Employe employe) {
        // Tu peux ajouter une logique ici (ex: générer un matricule Tunisair)
        return employeRepository.save(employe);
    }

    @Override
    public List<Employe> recupererTousLesEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public Employe recupererParId(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employé non trouvé avec l'id : " + id));
    }

    @Override
    public Employe modifierEmploye(Long id, Employe details) {
        Employe employe = recupererParId(id);
        employe.setNom(details.getNom());
        employe.setPrenom(details.getPrenom());
        employe.setEmail(details.getEmail());
        employe.setPoste(details.getPoste());
        // Ajoute les autres champs que tu as dans ton entité
        return employeRepository.save(employe);
    }

    @Override
    public void supprimerEmploye(Long id) {
        employeRepository.deleteById(id);
    }
}