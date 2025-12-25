package app.Enums;

public enum PlaneType {
    PASSENGER("Passenger"),
    CARGO("Cargo"),
    MILITARY("Military"),
    PRIVATE("private");

    private final String type;

    PlaneType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
