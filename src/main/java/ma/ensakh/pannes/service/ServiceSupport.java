package ma.ensakh.pannes.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;

abstract class ServiceSupport {
    @PersistenceContext(unitName = "PannesPU")
    protected EntityManager em;

    protected String required(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new BusinessException(field + " est obligatoire.");
        }
        String clean = value.strip();
        if (clean.length() > 255) {
            throw new BusinessException(field + " dépasse 255 caractères.");
        }
        return clean;
    }

    // Keep referenced records stable until the assignment or deletion commits.
    protected <T> T lock(Class<T> type, Long id) {
        T item = id == null ? null : em.find(type, id, LockModeType.PESSIMISTIC_WRITE);
        if (item == null) {
            throw new BusinessException("Enregistrement introuvable (" + type.getSimpleName() + ").");
        }
        return item;
    }

    protected void rejectReferences(String countQuery, Long id, String message) {
        if (em.createQuery(countQuery, Long.class).setParameter("id", id).getSingleResult() > 0) {
            throw new BusinessException(message);
        }
    }
}
