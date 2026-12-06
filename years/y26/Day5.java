package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;

public class Day5 {
    public static void run() throws Exception {
        String txt = Files.readString(Path.of("inputs/y26/day5.txt")).trim();
        String sample = Files.readString(Path.of("inputs/y26/day5-sample.txt")).trim();

        System.out.println("Year 2026 day 5, part 1 (Sample): " + solvePart1(sample));
        System.out.println("Year 2026 day 5, part 1: " + solvePart1(txt));
        System.out.println("Year 2026 day 5, part 2 (Sample): " + solvePart2(sample));
        System.out.println("Year 2026 day 5, part 2: " + solvePart2(txt));
    }

    // https://stackoverflow.com/questions/25130788/java-string-calculator
    // https://stackoverflow.com/questions/67098369/creating-a-simple-calculator-using-strings-in-java



    private static Object solvePart1(String input) {
        String[] buttons = input.split("\\] \\[");
        for (String entry : buttons){
            entry = entry.replace("\\[", "");
            entry = entry.replace("\\]", "");
            System.out.println(entry);
        }
        return 0;
    }

    private static Object solvePart2(String input) {
        return 0;
    }
}
