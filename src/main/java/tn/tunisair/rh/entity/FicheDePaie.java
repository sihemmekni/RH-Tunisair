package tn.tunisair.rh.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Data
public class FicheDePaie {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int mois;
    private int annee;
    private Double salaireBrut;
    private Double salaireNet;
    private String lienFichier;

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;
}
