package ma.ensakh.pannes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "pannes")
public class Panne {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPanne;
    private String description;
    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private PanneStatus statut = PanneStatus.DECLAREE;
    @Enumerated(EnumType.STRING)
    private PannePriority priorite;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "materiel_id", nullable = false)
    private Materiel materiel;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "technicien_id", nullable = false)
    private Technicien technicien;

    public Panne() {}
    public Long getIdPanne() { return idPanne; }
    public void setIdPanne(Long idPanne) { this.idPanne = idPanne; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public PanneStatus getStatut() { return statut; }
    public void setStatut(PanneStatus statut) { this.statut = statut; }
    public PannePriority getPriorite() { return priorite; }
    public void setPriorite(PannePriority priorite) { this.priorite = priorite; }
    public Materiel getMateriel() { return materiel; }
    public void setMateriel(Materiel materiel) { this.materiel = materiel; }
    public Technicien getTechnicien() { return technicien; }
    public void setTechnicien(Technicien technicien) { this.technicien = technicien; }
}
