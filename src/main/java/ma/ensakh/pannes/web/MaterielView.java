package ma.ensakh.pannes.web;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.util.List;
import ma.ensakh.pannes.model.Materiel;
import ma.ensakh.pannes.model.Site;
import ma.ensakh.pannes.model.Utilisateur;
import ma.ensakh.pannes.service.MaterielService;
import ma.ensakh.pannes.service.SiteService;
import ma.ensakh.pannes.service.UtilisateurService;

@Named
@ViewScoped
public class MaterielView extends CrudView<Materiel> {
    @EJB
    private MaterielService materielService;

    @EJB
    private SiteService siteService;

    @EJB
    private UtilisateurService utilisateurService;

    private String type;
    private String etat;
    private Long siteId;
    private Long utilisateurId;

    @Override
    protected List<Materiel> findRows() {
        return materielService.findAll();
    }

    @Override
    protected void loadRecord(Long id) {
        Materiel record = materielService.find(id);
        type = record.getType();
        etat = record.getEtat();
        siteId = record.getSite().getIdSite();
        utilisateurId = record.getUtilisateur().getIdUtilisateur();
    }

    @Override
    protected void persistRecord(Long id) {
        if (id == null) {
            materielService.create(type, etat, siteId, utilisateurId);
        } else {
            materielService.update(id, type, etat, siteId, utilisateurId);
        }
    }

    @Override
    protected void deleteRecord(Long id) {
        materielService.delete(id);
    }

    @Override
    protected void clearFields() {
        type = null;
        etat = null;
        siteId = null;
        utilisateurId = null;
    }

    public List<Site> getSites() {
        return requestList("sites", siteService::findAll);
    }

    public List<Utilisateur> getUtilisateurs() {
        return requestList("utilisateurs", utilisateurService::findAll);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public Long getSiteId() {
        return siteId;
    }

    public void setSiteId(Long siteId) {
        this.siteId = siteId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }
}
