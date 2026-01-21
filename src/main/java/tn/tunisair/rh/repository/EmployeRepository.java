package tn.tunisair.rh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.tunisair.rh.entity.Employe;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {

}