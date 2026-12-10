package ma.ensakh.pannes.service;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import ma.ensakh.pannes.model.Materiel;
import ma.ensakh.pannes.model.Panne;
import ma.ensakh.pannes.model.PannePriority;
import ma.ensakh.pannes.model.PanneStatus;
import ma.ensakh.pannes.model.Technicien;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class PanneService extends ServiceSupport {
    private static final String SELECT = "SELECT e FROM Panne e JOIN FETCH e.materiel JOIN FETCH e.technicien";

    public List<Panne> findAll() {
        return em.createQuery(SELECT + " ORDER BY e.date DESC, e.idPanne DESC", Panne.class).getResultList();
    }

    public Panne find(Long id) {
        return em.createQuery(SELECT + " WHERE e.idPanne = :id", Panne.class)
                .setParameter("id", id).getResultList().stream().findFirst()
                .orElseThrow(() -> new BusinessException("Enregistrement introuvable (Panne)."));
    }

    public Panne create(String description, LocalDateTime date, PannePriority priorite, Long materielId, Long technicienId) {
        Panne item = new Panne();
        item.setStatut(PanneStatus.DECLAREE);
        if (date == null) {
            date = LocalDateTime.now();
        }
        apply(item, description, date, priorite, materielId, technicienId);
        em.persist(item);
        return item;
    }

    public void update(Long id, String description, LocalDateTime date, PannePriority priorite, Long materielId, Long technicienId) {
        apply(lock(Panne.class, id), description, date, priorite, materielId, technicienId);
    }

    private void apply(Panne item, String description, LocalDateTime date, PannePriority priorite, Long materielId, Long technicienId) {
        if (priorite == null) {
            throw new BusinessException("La priorité est obligatoire.");
        }
        if (date == null) {
            throw new BusinessException("La date est obligatoire.");
        }
        item.setDescription(required(description, "La description"));
        item.setDate(date);
        item.setPriorite(priorite);
        item.setMateriel(lock(Materiel.class, materielId));
        item.setTechnicien(lock(Technicien.class, technicienId));
    }

    public void delete(Long id) {
        Panne item = lock(Panne.class, id);
        em.remove(item);
    }

    public List<Panne> findByStatus(PanneStatus status) {
        if (status == null) {
            return findAll();
        }
        return em.createQuery(SELECT + " WHERE e.statut = :status ORDER BY e.date DESC, e.idPanne DESC", Panne.class)
                .setParameter("status", status).getResultList();
    }

    public List<Panne> findInProgress() {
        return findByStatus(PanneStatus.EN_COURS);
    }

    public Map<PanneStatus, Long> countByStatus() {
        Map<PanneStatus, Long> counts = new EnumMap<>(PanneStatus.class);
        em.createQuery("SELECT p.statut, COUNT(p) FROM Panne p GROUP BY p.statut", Object[].class)
                .getResultList()
                .forEach(row -> counts.put((PanneStatus) row[0], (Long) row[1]));
        return counts;
    }

    public void transition(Long id, PanneStatus target) {
        Panne panne = lock(Panne.class, id);
        PanneStatus next = panne.getStatut().getNext();
        if (target == null || target != next) {
            throw new BusinessException("Changement de statut impossible depuis " + panne.getStatut() + ".");
        }
        panne.setStatut(target);
    }
}
