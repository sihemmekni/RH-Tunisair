package tn.tunisair.rh.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
public class Absence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private LocalTime heureDebut;
    private Integer dureeMinutes;
    private String motif;
    private String statut; // JUSTIFIE, NON_JUSTIFIE, EN_ATTENTE

    // Pour stocker le nom ou le chemin du certificat médical / justificatif
    private String justificatifUrl;

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;
}


