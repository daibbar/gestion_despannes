package ma.ensakh.pannes.model;

public enum PannePriority {
    BASSE("Basse"),
    MOYENNE("Moyenne"),
    HAUTE("Haute"),
    CRITIQUE("Critique");

    private final String label;

    PannePriority(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
