package tn.essat.smartlibserver.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Emprunt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "livre_id")
    private Livre livre;

    @ManyToOne(optional = false)
    @JoinColumn(name = "adherent_id")
    private Adherent adherent;

    @Column(nullable = false)
    private LocalDate dateEmprunt;

    private LocalDate dateRetour; // null tant que le livre n'est pas rendu

    public Emprunt() {
    }

    public Emprunt(Livre livre, Adherent adherent, LocalDate dateEmprunt, LocalDate dateRetour) {
        this.livre = livre;
        this.adherent = adherent;
        this.dateEmprunt = dateEmprunt;
        this.dateRetour = dateRetour;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Livre getLivre() { return livre; }
    public void setLivre(Livre livre) { this.livre = livre; }

    public Adherent getAdherent() { return adherent; }
    public void setAdherent(Adherent adherent) { this.adherent = adherent; }

    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public void setDateEmprunt(LocalDate dateEmprunt) { this.dateEmprunt = dateEmprunt; }

    public LocalDate getDateRetour() { return dateRetour; }
    public void setDateRetour(LocalDate dateRetour) { this.dateRetour = dateRetour; }
}