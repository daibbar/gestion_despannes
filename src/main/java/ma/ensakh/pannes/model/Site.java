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
@Table(name = "sites")
public class Site {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSite;
    private String nom;
    private String localisation;

    @OneToMany(mappedBy = "site")
    private List<Utilisateur> utilisateurs = new ArrayList<>();
    @OneToMany(mappedBy = "site")
    private List<Materiel> materiels = new ArrayList<>();

    public Site() {}
    public Long getIdSite() { return idSite; }
    public void setIdSite(Long idSite) { this.idSite = idSite; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }
    public List<Utilisateur> getUtilisateurs() { return utilisateurs; }
    public void setUtilisateurs(List<Utilisateur> utilisateurs) { this.utilisateurs = utilisateurs; }
    public List<Materiel> getMateriels() { return materiels; }
    public void setMateriels(List<Materiel> materiels) { this.materiels = materiels; }
}
