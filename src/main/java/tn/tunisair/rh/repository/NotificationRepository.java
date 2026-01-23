package tn.tunisair.rh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.tunisair.rh.entity.Notification;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // On utilise DateEnvoi pour correspondre à la variable de l'entité
    List<Notification> findByEmployeIdOrderByDateEnvoiDesc(Long employeId);
}