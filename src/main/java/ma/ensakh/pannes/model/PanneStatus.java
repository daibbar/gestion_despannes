package ma.ensakh.pannes.model;

public enum PanneStatus {
    DECLAREE,
    EN_COURS,
    RESOLUE,
    CLOTUREE;

    public PanneStatus getNext() {
        return switch (this) {
            case DECLAREE -> EN_COURS;
            case EN_COURS -> RESOLUE;
            case RESOLUE -> CLOTUREE;
            case CLOTUREE -> null;
        };
    }

    public String getLabel() {
        return switch (this) {
            case DECLAREE -> "Déclarée";
            case EN_COURS -> "En cours";
            case RESOLUE -> "Résolue";
            case CLOTUREE -> "Clôturée";
        };
    }

    public String getActionLabel() {
        return switch (this) {
            case DECLAREE -> "Démarrer";
            case EN_COURS -> "Résoudre";
            case RESOLUE -> "Clôturer";
            case CLOTUREE -> "";
        };
    }
}
