package ma.ensakh.pannes.service;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import java.util.List;
import ma.ensakh.pannes.model.Materiel;
import ma.ensakh.pannes.model.Site;
import ma.ensakh.pannes.model.Utilisateur;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class MaterielService extends ServiceSupport {
    private static final String SELECT = "SELECT e FROM Materiel e JOIN FETCH e.site JOIN FETCH e.utilisateur";

    public List<Materiel> findAll() {
        return em.createQuery(SELECT + " ORDER BY e.idMateriel", Materiel.class).getResultList();
    }

    public Materiel find(Long id) {
        return em.createQuery(SELECT + " WHERE e.idMateriel = :id", Materiel.class)
                .setParameter("id", id).getResultList().stream().findFirst()
                .orElseThrow(() -> new BusinessException("Enregistrement introuvable (Materiel)."));
    }

    public Materiel create(String type, String etat, Long siteId, Long utilisateurId) {
        Materiel item = new Materiel();
        apply(item, type, etat, siteId, utilisateurId);
        em.persist(item);
        return item;
    }

    public void update(Long id, String type, String etat, Long siteId, Long utilisateurId) {
        apply(lock(Materiel.class, id), type, etat, siteId, utilisateurId);
    }

    private void apply(Materiel item, String type, String etat, Long siteId, Long utilisateurId) {
        Utilisateur utilisateur = lock(Utilisateur.class, utilisateurId);
        Site site = lock(Site.class, siteId);
        if (!siteId.equals(utilisateur.getSite().getIdSite())) {
            throw new BusinessException("Le matériel et son utilisateur doivent appartenir au même site.");
        }
        item.setType(required(type, "Le type"));
        item.setEtat(required(etat, "L’état"));
        item.setSite(site);
        item.setUtilisateur(utilisateur);
    }

    public void delete(Long id) {
        Materiel item = lock(Materiel.class, id);
        rejectReferences("SELECT COUNT(r) FROM Panne r WHERE r.materiel.idMateriel = :id",
                id, "Ce matériel possède un historique de pannes.");
        em.remove(item);
    }
}
