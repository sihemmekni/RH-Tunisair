package tn.tunisair.rh.entity;


import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String matricule;

    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String poste;
    private String departement;

    private Integer soldeConges;
    private Integer soldeAbsence;

    private String role; // ADMIN, MANAGER, EMPLOYE

    // --- RELATION RÉFLEXIVE (La Hiérarchie) ---

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Employe manager; // Un employé a un seul manager

    @OneToMany(mappedBy = "manager")
    private List<Employe> subordonnes; // Un manager a plusieurs subordonnés

    // --- RELATIONS VERS LES AUTRES CLASSES ---

    @OneToMany(mappedBy = "employe")
    private List<Pointage> pointages;

    @OneToMany(mappedBy = "employe")
    private List<Conge> conges;

    @OneToMany(mappedBy = "employe")
    private List<FicheDePaie> fichesDePaie;

    @OneToMany(mappedBy = "employe")
    private List<Document> documents;

    @OneToMany(mappedBy = "employe")
    private List<Notification> notifications;
}