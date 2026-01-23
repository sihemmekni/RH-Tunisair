package tn.tunisair.rh.service;

import tn.tunisair.rh.entity.Notification;
import java.util.List;

public interface NotificationService {
    Notification envoyerNotification(Notification notification);
    List<Notification> getNotificationsEmploye(Long employeId);
    void marquerCommeLue(Long notificationId);
}