package tn.tunisair.rh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.tunisair.rh.entity.Employe;
import java.util.Optional;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {
    // Méthode utile pour la connexion (Login) plus tard
    Optional<Employe> findByEmail(String email);
}