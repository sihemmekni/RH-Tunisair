package tn.tunisair.rh.service;

import org.springframework.stereotype.Service;
import tn.tunisair.rh.entity.Notification;
import tn.tunisair.rh.repository.NotificationRepository;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public Notification envoyerNotification(Notification notification) {
        // Correction : utiliser dateEnvoi car dateCreation n'existe pas dans ton entité
        notification.setDateEnvoi(LocalDateTime.now());
        // Correction : utiliser estLu car lue n'existe pas dans ton entité
        notification.setEstLu(false);
        return notificationRepository.save(notification);
    }

    @Override
    public List<Notification> getNotificationsEmploye(Long employeId) {
        // Correction : utiliser le nom de méthode qui correspond à dateEnvoi
        return notificationRepository.findByEmployeIdOrderByDateEnvoiDesc(employeId);
    }

    @Override
    public void marquerCommeLue(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));
        // Correction : utiliser setEstLu
        notification.setEstLu(true);
        notificationRepository.save(notification);
    }
}