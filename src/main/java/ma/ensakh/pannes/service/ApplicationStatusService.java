package ma.ensakh.pannes.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class ApplicationStatusService {
    @PersistenceContext(unitName = "PannesPU")
    private EntityManager entityManager;

    public boolean isDatabaseAvailable() {
        entityManager.createNativeQuery("SELECT 1").getSingleResult();
        return true;
    }
}
