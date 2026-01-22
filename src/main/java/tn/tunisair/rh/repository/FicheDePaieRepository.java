package tn.tunisair.rh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.tunisair.rh.entity.FicheDePaie;
import java.util.List;

@Repository
public interface FicheDePaieRepository extends JpaRepository<FicheDePaie, Long> {
    // Utile pour afficher toutes les fiches de paie d'un employé spécifique
    List<FicheDePaie> findByEmployeId(Long employeId);
}