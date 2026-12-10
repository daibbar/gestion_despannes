package ma.ensakh.pannes.service;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import java.util.regex.Pattern;
import java.util.List;
import ma.ensakh.pannes.model.Site;
import ma.ensakh.pannes.model.Utilisateur;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class UtilisateurService extends ServiceSupport {
    private static final String SELECT = "SELECT e FROM Utilisateur e JOIN FETCH e.site";

    private static final Pattern EMAIL = Pattern.compile("[^\\s@]+@[^\\s@]+\\.[^\\s@]+");

    public List<Utilisateur> findAll() {
        return em.createQuery(SELECT + " ORDER BY e.idUtilisateur", Utilisateur.class).getResultList();
    }

    public Utilisateur find(Long id) {
        return em.createQuery(SELECT + " WHERE e.idUtilisateur = :id", Utilisateur.class)
                .setParameter("id", id).getResultList().stream().findFirst()
                .orElseThrow(() -> new BusinessException("Enregistrement introuvable (Utilisateur)."));
    }

    public Utilisateur create(String nom, String email, Long siteId) {
        Utilisateur item = new Utilisateur();
        apply(item, nom, email, siteId);
        em.persist(item);
        return item;
    }

    public void update(Long id, String nom, String email, Long siteId) {
        apply(lock(Utilisateur.class, id), nom, email, siteId);
    }

    private void apply(Utilisateur item, String nom, String email, Long siteId) {
        String adresse = required(email, "L’adresse électronique");
        if (!EMAIL.matcher(adresse).matches()) {
            throw new BusinessException("Adresse électronique invalide.");
        }
        Site site = lock(Site.class, siteId);
        if (item.getIdUtilisateur() != null && !siteId.equals(item.getSite().getIdSite())) {
            rejectReferences("SELECT COUNT(m) FROM Materiel m WHERE m.utilisateur.idUtilisateur = :id",
                    item.getIdUtilisateur(), "Réaffectez le matériel avant de changer de site.");
        }
        item.setNom(required(nom, "Le nom"));
        item.setEmail(adresse);
        item.setSite(site);
    }

    public void delete(Long id) {
        Utilisateur item = lock(Utilisateur.class, id);
        rejectReferences("SELECT COUNT(r) FROM Materiel r WHERE r.utilisateur.idUtilisateur = :id",
                id, "Du matériel est affecté à cet utilisateur.");
        em.remove(item);
    }
}
