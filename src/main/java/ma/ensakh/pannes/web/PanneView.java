package ma.ensakh.pannes.web;

import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;
import ma.ensakh.pannes.model.Materiel;
import ma.ensakh.pannes.model.Panne;
import ma.ensakh.pannes.model.PannePriority;
import ma.ensakh.pannes.model.PanneStatus;
import ma.ensakh.pannes.model.Technicien;
import ma.ensakh.pannes.service.BusinessException;
import ma.ensakh.pannes.service.MaterielService;
import ma.ensakh.pannes.service.PanneService;
import ma.ensakh.pannes.service.TechnicienService;

@Named
@ViewScoped
public class PanneView extends CrudView<Panne> {
    @EJB
    private MaterielService materielService;

    @EJB
    private PanneService panneService;

    @EJB
    private TechnicienService technicienService;

    private String description;
    private String date;
    private LocalDateTime originalDate;
    private PannePriority priorite;
    private Long materielId;
    private Long technicienId;
    private PanneStatus statusFilter;

    @Override
    protected List<Panne> findRows() {
        return panneService.findByStatus(statusFilter);
    }

    @Override
    protected void loadRecord(Long id) {
        Panne record = panneService.find(id);
        description = record.getDescription();
        originalDate = record.getDate();
        date = originalDate == null ? null : originalDate.truncatedTo(ChronoUnit.MILLIS).toString();
        priorite = record.getPriorite();
        materielId = record.getMateriel().getIdMateriel();
        technicienId = record.getTechnicien().getIdTechnicien();
    }

    @Override
    protected void persistRecord(Long id) {
        LocalDateTime parsedDate = parseDate();
        if (id == null) {
            panneService.create(description, parsedDate, priorite, materielId, technicienId);
        } else {
            panneService.update(id, description, parsedDate, priorite, materielId, technicienId);
        }
    }

    @Override
    protected void deleteRecord(Long id) {
        panneService.delete(id);
    }

    @Override
    protected void clearFields() {
        description = null;
        date = null;
        originalDate = null;
        priorite = null;
        materielId = null;
        technicienId = null;
    }

    public List<Materiel> getMateriels() {
        return requestList("materiels", materielService::findAll);
    }

    public List<Technicien> getTechniciens() {
        return requestList("techniciens", technicienService::findAll);
    }

    public PannePriority[] getPriorites() {
        return PannePriority.values();
    }

    public PanneStatus[] getStatuts() {
        return PanneStatus.values();
    }

    public PanneStatus getStatusFilter() {
        return statusFilter;
    }

    public void setStatusFilter(PanneStatus statusFilter) {
        this.statusFilter = statusFilter;
        refreshRows();
    }

    public void advance() {
        perform(() -> {
            String value = FacesContext.getCurrentInstance().getExternalContext()
                    .getRequestParameterMap().getOrDefault("target", "");
            PanneStatus target;
            try {
                target = PanneStatus.valueOf(value);
            } catch (IllegalArgumentException exception) {
                throw new BusinessException("Sélectionnez un statut valide.");
            }
            panneService.transition(selectedId(), target);
            refreshRows();
        }, "Statut mis à jour.");
    }

    private LocalDateTime parseDate() {
        if (date == null || date.isBlank()) {
            return null;
        }
        try {
            LocalDateTime parsed = LocalDateTime.parse(date);
            // The HTML control displays milliseconds at most. Keep the original precision on an unchanged date.
            if (originalDate != null && parsed.equals(originalDate.truncatedTo(ChronoUnit.MILLIS))) {
                return originalDate;
            }
            return parsed;
        } catch (DateTimeParseException exception) {
            throw new BusinessException("Saisissez une date et une heure valides.");
        }
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public PannePriority getPriorite() {
        return priorite;
    }

    public void setPriorite(PannePriority priorite) {
        this.priorite = priorite;
    }

    public Long getMaterielId() {
        return materielId;
    }

    public void setMaterielId(Long materielId) {
        this.materielId = materielId;
    }

    public Long getTechnicienId() {
        return technicienId;
    }

    public void setTechnicienId(Long technicienId) {
        this.technicienId = technicienId;
    }
}
