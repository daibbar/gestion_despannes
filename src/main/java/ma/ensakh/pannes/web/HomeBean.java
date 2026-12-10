package ma.ensakh.pannes.web;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.util.List;
import java.util.Map;
import ma.ensakh.pannes.model.Panne;
import ma.ensakh.pannes.model.PannePriority;
import ma.ensakh.pannes.model.PanneStatus;
import ma.ensakh.pannes.service.ApplicationStatusService;
import ma.ensakh.pannes.service.PanneService;

@Named
@RequestScoped
public class HomeBean {
    @EJB
    private ApplicationStatusService statusService;

    @EJB
    private PanneService panneService;

    private List<Panne> inProgress;
    private Map<PanneStatus, Long> counts;
    private String databaseStatus;

    public List<Panne> getInProgress() {
        if (inProgress == null) {
            inProgress = panneService.findInProgress();
        }
        return inProgress;
    }

    public int getActiveCount() {
        return getInProgress().size();
    }

    public long getCriticalCount() {
        return getInProgress().stream().filter(panne -> panne.getPriorite() == PannePriority.CRITIQUE).count();
    }

    public long getDeclaredCount() {
        return count(PanneStatus.DECLAREE);
    }

    public long getClosedCount() {
        return count(PanneStatus.CLOTUREE);
    }

    private long count(PanneStatus status) {
        if (counts == null) {
            counts = panneService.countByStatus();
        }
        return counts.getOrDefault(status, 0L);
    }

    public String getDatabaseStatus() {
        if (databaseStatus == null) {
            try {
                databaseStatus = statusService.isDatabaseAvailable() ? "Connectée" : "Indisponible";
            } catch (RuntimeException exception) {
                databaseStatus = "Indisponible";
            }
        }
        return databaseStatus;
    }
}
