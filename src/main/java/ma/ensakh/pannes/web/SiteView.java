package ma.ensakh.pannes.web;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.util.List;
import ma.ensakh.pannes.model.Site;
import ma.ensakh.pannes.service.SiteService;

@Named
@ViewScoped
public class SiteView extends CrudView<Site> {
    @EJB
    private SiteService siteService;

    private String nom;
    private String localisation;

    @Override
    protected List<Site> findRows() {
        return siteService.findAll();
    }

    @Override
    protected void loadRecord(Long id) {
        Site record = siteService.find(id);
        nom = record.getNom();
        localisation = record.getLocalisation();
    }

    @Override
    protected void persistRecord(Long id) {
        if (id == null) {
            siteService.create(nom, localisation);
        } else {
            siteService.update(id, nom, localisation);
        }
    }

    @Override
    protected void deleteRecord(Long id) {
        siteService.delete(id);
    }

    @Override
    protected void clearFields() {
        nom = null;
        localisation = null;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }
}
