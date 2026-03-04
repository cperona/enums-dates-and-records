public enum Level {
    LOW("green"),
    MEDIUM("yellow"),
    HIGH("red");

    private final String color;

    Level(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public Level next() {
        switch (this) {
            case LOW:
                return MEDIUM;
            case MEDIUM:
                return HIGH;
            default:
                return this;
        }
    }

    public Level previous() {
        switch (this) {
            case HIGH:
                return MEDIUM;
            case MEDIUM:
                return LOW;
            default:
                return this;
        }
    }

    // Return null if the input is null or does not match any Level
    public static Level fromString(String name) {
        if (name == null) {
            return null;
        }
        try {
            return Level.valueOf(name.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}