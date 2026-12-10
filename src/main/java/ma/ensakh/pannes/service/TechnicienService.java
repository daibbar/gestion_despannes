package ma.ensakh.pannes.service;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import java.util.List;
import ma.ensakh.pannes.model.Technicien;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class TechnicienService extends ServiceSupport {
    private static final String SELECT = "SELECT e FROM Technicien e";

    public List<Technicien> findAll() {
        return em.createQuery(SELECT + " ORDER BY e.idTechnicien", Technicien.class).getResultList();
    }

    public Technicien find(Long id) {
        return em.createQuery(SELECT + " WHERE e.idTechnicien = :id", Technicien.class)
                .setParameter("id", id).getResultList().stream().findFirst()
                .orElseThrow(() -> new BusinessException("Enregistrement introuvable (Technicien)."));
    }

    public Technicien create(String nom, String specialite) {
        Technicien item = new Technicien();
        apply(item, nom, specialite);
        em.persist(item);
        return item;
    }

    public void update(Long id, String nom, String specialite) {
        apply(lock(Technicien.class, id), nom, specialite);
    }

    private void apply(Technicien item, String nom, String specialite) {
        item.setNom(required(nom, "Le nom"));
        item.setSpecialite(required(specialite, "La spécialité"));
    }

    public void delete(Long id) {
        Technicien item = lock(Technicien.class, id);
        rejectReferences("SELECT COUNT(r) FROM Panne r WHERE r.technicien.idTechnicien = :id",
                id, "Ce technicien est affecté à une panne.");
        em.remove(item);
    }
}
