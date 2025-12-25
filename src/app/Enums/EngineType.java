package app.Enums;

public enum EngineType {
    ELECTRICAL("Electrical"),
    DIESEL("Diesel"),
    PETROL("petrol");

    private final String description;

    EngineType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
