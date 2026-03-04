public class Task {
    private Level level = Level.LOW;

    public void incrementLevel() {
        this.level = this.level.next();
    }

    public void decrementLevel() {
        this.level = this.level.previous();
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }
}