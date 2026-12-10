package ma.ensakh.pannes.web;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import ma.ensakh.pannes.service.BusinessException;

public abstract class CrudView<T> implements Serializable {
    private Long id;

    public Long getId() {
        return id;
    }

    public List<T> getRows() {
        return requestList("rows", this::findRows);
    }

    @SuppressWarnings("unchecked")
    protected <E> List<E> requestList(String name, Supplier<List<E>> loader) {
        return (List<E>) requestMap().computeIfAbsent(cacheKey(name), key -> loader.get());
    }

    protected void refreshRows() {
        requestMap().remove(cacheKey("rows"));
    }

    private String cacheKey(String name) {
        return getClass().getName() + "." + name;
    }

    private Map<String, Object> requestMap() {
        return FacesContext.getCurrentInstance().getExternalContext().getRequestMap();
    }

    public void edit() {
        perform(() -> {
            Long selectedId = selectedId();
            loadRecord(selectedId);
            id = selectedId;
        }, null);
    }

    public void save() {
        boolean creating = id == null;
        perform(() -> {
            persistRecord(id);
            refreshRows();
            cancel();
        }, creating ? "Enregistrement ajouté." : "Modifications enregistrées.");
    }

    public void delete() {
        perform(() -> {
            Long selectedId = selectedId();
            deleteRecord(selectedId);
            refreshRows();
            if (selectedId.equals(id)) {
                cancel();
            }
        }, "Enregistrement supprimé.");
    }

    protected Long selectedId() {
        String value = FacesContext.getCurrentInstance().getExternalContext()
                .getRequestParameterMap().get("recordId");
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException exception) {
            throw new BusinessException("Sélectionnez un enregistrement valide.");
        }
    }

    public void cancel() {
        id = null;
        clearFields();
    }

    protected void perform(Runnable action, String successMessage) {
        FacesContext faces = FacesContext.getCurrentInstance();
        try {
            action.run();
            if (successMessage != null) {
                faces.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, successMessage, null));
            }
        } catch (BusinessException exception) {
            faces.validationFailed();
            faces.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, exception.getMessage(), null));
        }
    }

    protected abstract List<T> findRows();

    protected abstract void loadRecord(Long id);

    protected abstract void persistRecord(Long id);

    protected abstract void deleteRecord(Long id);

    protected abstract void clearFields();
}
