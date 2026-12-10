package ma.ensakh.pannes.web;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.util.List;
import ma.ensakh.pannes.model.Site;
import ma.ensakh.pannes.model.Utilisateur;
import ma.ensakh.pannes.service.SiteService;
import ma.ensakh.pannes.service.UtilisateurService;

@Named
@ViewScoped
public class UtilisateurView extends CrudView<Utilisateur> {
    @EJB
    private SiteService siteService;

    @EJB
    private UtilisateurService utilisateurService;

    private String nom;
    private String email;
    private Long siteId;

    @Override
    protected List<Utilisateur> findRows() {
        return utilisateurService.findAll();
    }

    @Override
    protected void loadRecord(Long id) {
        Utilisateur record = utilisateurService.find(id);
        nom = record.getNom();
        email = record.getEmail();
        siteId = record.getSite().getIdSite();
    }

    @Override
    protected void persistRecord(Long id) {
        if (id == null) {
            utilisateurService.create(nom, email, siteId);
        } else {
            utilisateurService.update(id, nom, email, siteId);
        }
    }

    @Override
    protected void deleteRecord(Long id) {
        utilisateurService.delete(id);
    }

    @Override
    protected void clearFields() {
        nom = null;
        email = null;
        siteId = null;
    }

    public List<Site> getSites() {
        return requestList("sites", siteService::findAll);
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getSiteId() {
        return siteId;
    }

    public void setSiteId(Long siteId) {
        this.siteId = siteId;
    }
}
