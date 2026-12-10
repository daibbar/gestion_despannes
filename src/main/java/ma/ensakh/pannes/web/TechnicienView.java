package ma.ensakh.pannes.web;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.util.List;
import ma.ensakh.pannes.model.Technicien;
import ma.ensakh.pannes.service.TechnicienService;

@Named
@ViewScoped
public class TechnicienView extends CrudView<Technicien> {
    @EJB
    private TechnicienService technicienService;

    private String nom;
    private String specialite;

    @Override
    protected List<Technicien> findRows() {
        return technicienService.findAll();
    }

    @Override
    protected void loadRecord(Long id) {
        Technicien record = technicienService.find(id);
        nom = record.getNom();
        specialite = record.getSpecialite();
    }

    @Override
    protected void persistRecord(Long id) {
        if (id == null) {
            technicienService.create(nom, specialite);
        } else {
            technicienService.update(id, nom, specialite);
        }
    }

    @Override
    protected void deleteRecord(Long id) {
        technicienService.delete(id);
    }

    @Override
    protected void clearFields() {
        nom = null;
        specialite = null;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
}
