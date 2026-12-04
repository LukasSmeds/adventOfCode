package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;

public class Day3 {
    public static void run() throws Exception {
        String txt = Files.readString(Path.of("inputs/y26/day3.txt")).trim();

        System.out.println("Year 2026 day 1, part 1: " + solvePart1(txt));
        System.out.println("Year 2026 day 1, part 2: " + solvePart2(txt));
    }

    // https://stackoverflow.com/questions/49562415/read-a-matrix-from-a-txt-and-store-it-in-a-2d-array-in-java

    private static Object solvePart1(String input) {
        return 0;
    }

    private static Object solvePart2(String input) {
        return 0;
    }
}
