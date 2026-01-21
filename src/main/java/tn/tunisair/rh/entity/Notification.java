package tn.tunisair.rh.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String message;
    private LocalDateTime dateEnvoi;
    private boolean estLu = false;

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;
}