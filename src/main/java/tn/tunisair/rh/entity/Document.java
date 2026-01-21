package tn.tunisair.rh.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Exemple : "Attestation de travail", "Fiche de pointage", "Attestation de salaire"
    private String typeDocument;

    private LocalDateTime dateDemande;

    // Statuts possibles : "EN_ATTENTE", "APPROUVÉ", "PRÊT", "REJETÉ"
    private String statut;

    // Lien vers le fichier PDF généré une fois que la demande est prête
    private String lienFichier;

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe; // L'employé qui a fait la demande
}