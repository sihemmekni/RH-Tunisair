package tn.tunisair.rh.controller;

import org.springframework.web.bind.annotation.*;
import tn.tunisair.rh.entity.Notification;
import tn.tunisair.rh.service.NotificationService;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/employe/{employeId}")
    public List<Notification> getMyNotifications(@PathVariable Long employeId) {
        return notificationService.getNotificationsEmploye(employeId);
    }

    @PutMapping("/{id}/lire")
    public void lire(@PathVariable Long id) {
        notificationService.marquerCommeLue(id);
    }
}