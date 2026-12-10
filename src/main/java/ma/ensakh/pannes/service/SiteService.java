package ma.ensakh.pannes.service;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import java.util.List;
import ma.ensakh.pannes.model.Site;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class SiteService extends ServiceSupport {
    private static final String SELECT = "SELECT e FROM Site e";

    public List<Site> findAll() {
        return em.createQuery(SELECT + " ORDER BY e.idSite", Site.class).getResultList();
    }

    public Site find(Long id) {
        return em.createQuery(SELECT + " WHERE e.idSite = :id", Site.class)
                .setParameter("id", id).getResultList().stream().findFirst()
                .orElseThrow(() -> new BusinessException("Enregistrement introuvable (Site)."));
    }

    public Site create(String nom, String localisation) {
        Site item = new Site();
        apply(item, nom, localisation);
        em.persist(item);
        return item;
    }

    public void update(Long id, String nom, String localisation) {
        apply(lock(Site.class, id), nom, localisation);
    }

    private void apply(Site item, String nom, String localisation) {
        item.setNom(required(nom, "Le nom"));
        item.setLocalisation(required(localisation, "La localisation"));
    }

    public void delete(Long id) {
        Site item = lock(Site.class, id);
        rejectReferences("SELECT COUNT(r) FROM Utilisateur r WHERE r.site.idSite = :id",
                id, "Ce site compte encore des utilisateurs.");
        rejectReferences("SELECT COUNT(r) FROM Materiel r WHERE r.site.idSite = :id",
                id, "Ce site contient encore du matériel.");
        em.remove(item);
    }
}
