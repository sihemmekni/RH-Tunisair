package tn.tunisair.rh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.tunisair.rh.entity.Pointage;
import java.util.List;

@Repository
public interface PointageRepository extends JpaRepository<Pointage, Long> {
    // Pour voir tous les pointages d'un seul employé
    List<Pointage> findByEmployeId(Long employeId);
}