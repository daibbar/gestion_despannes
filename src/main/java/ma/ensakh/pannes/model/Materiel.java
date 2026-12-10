package ma.ensakh.pannes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "materiels")
public class Materiel {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMateriel;
    private String type;
    private String etat;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "site_id", nullable = false)
    private Site site;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;
    @OneToMany(mappedBy = "materiel")
    private List<Panne> pannes = new ArrayList<>();

    public Materiel() {}
    public Long getIdMateriel() { return idMateriel; }
    public void setIdMateriel(Long idMateriel) { this.idMateriel = idMateriel; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }
    public Site getSite() { return site; }
    public void setSite(Site site) { this.site = site; }
    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
    public List<Panne> getPannes() { return pannes; }
    public void setPannes(List<Panne> pannes) { this.pannes = pannes; }
}
