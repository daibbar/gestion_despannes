package ma.ensakh.pannes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "techniciens")
public class Technicien {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTechnicien;
    private String nom;
    private String specialite;

    @OneToMany(mappedBy = "technicien")
    private List<Panne> pannes = new ArrayList<>();

    public Technicien() {}
    public Long getIdTechnicien() { return idTechnicien; }
    public void setIdTechnicien(Long idTechnicien) { this.idTechnicien = idTechnicien; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    public List<Panne> getPannes() { return pannes; }
    public void setPannes(List<Panne> pannes) { this.pannes = pannes; }
}
