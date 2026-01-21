package tn.tunisair.rh.entity;

import jakarta.persistence.*; // Pour @Entity, @Id, @ManyToOne, etc.
import lombok.Data;          // Pour générer les Getters et Setters automatiquement
import java.time.LocalDate;   // Pour la date du jour
import java.time.LocalTime;   // Pour l'heure d'arrivée et de départ

@Entity
@Data
public class Pointage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private LocalTime heureArrivee;
    private LocalTime heureDepart;
    private Long minutesRetard;

    // Pour indiquer : "PRESENT", "RETARD" ou "ABSENT"
    private String statut;

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;
}