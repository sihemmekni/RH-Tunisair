package tn.tunisair.rh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.tunisair.rh.entity.Conge;

@Repository
public interface CongeRepository extends JpaRepository<Conge, Long> {
}