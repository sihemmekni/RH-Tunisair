package tn.tunisair.rh.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Data
public class Conge {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String type; // Annuel, Maladie
    private String motif;
    private String statut; // EN_ATTENTE, ACCEPTE, REFUSE

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;
}
