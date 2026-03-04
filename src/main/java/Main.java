public class Main {
    public static void main(String[] args) {
        printWeekdayOrWeekend(Day.TUESDAY);

        // Examples of converting Strings to Level safely
        String[] inputs = {"medium", "HIGH", "invalid", null};
        for (String in : inputs) {
            Level lvl = Level.fromString(in);
            if (lvl != null) {
                System.out.println("Parsed '" + in + "' as " + lvl + " with color " + lvl.getColor());
            } else {
                System.out.println("Invalid level: " + in);
            }
        }

        // Demonstrate Task increment/decrement
        Task t = new Task();
        System.out.println("Initial level: " + t.getLevel());
        t.incrementLevel();
        System.out.println("After increment: " + t.getLevel());
        t.incrementLevel();
        System.out.println("After increment: " + t.getLevel());
        t.incrementLevel();
        System.out.println("After increment (should stay at HIGH): " + t.getLevel());
        t.decrementLevel();
        System.out.println("After decrement: " + t.getLevel());
    }

    private static void printWeekdayOrWeekend(Day day) {
        if (day.equals(Day.SATURDAY) || day.equals(Day.SUNDAY)) {
            System.out.println("Weekend");
        } else {
            System.out.println("Weekday");
        }
    }
}