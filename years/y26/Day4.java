package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;

public class Day4 {
    public static void run() throws Exception {
        String txt = Files.readString(Path.of("inputs/y26/day4.txt")).trim();
        String sample = Files.readString(Path.of("inputs/y26/day4-sample.txt")).trim();

        System.out.println("Year 2026 day 1, part 1 (Sample): " + solvePart1(sample));
        System.out.println("Year 2026 day 1, part 1: " + solvePart1(txt));
        System.out.println("Year 2026 day 1, part 2 (Sample): " + solvePart2(sample));
        System.out.println("Year 2026 day 1, part 2: " + solvePart2(txt));
    }

    // https://www.geeksforgeeks.org/dsa/repeated-substring/
    // https://www.geeksforgeeks.org/dsa/minimum-number-of-times-a-has-to-be-repeated-such-that-b-is-a-substring-of-it/
    // https://www.geeksforgeeks.org/dsa/longest-palindromic-subsequence-dp-12/

    private static boolean hasQuestion(String toCheck){
        return toCheck.contains("?");
    }

    private static Object solvePart1(String input) {
        int instrCount = 0;
        input.lines().forEach(line -> {
            if (hasQuestion(line)){

            }
        });
    }

    private static Object solvePart2(String input) {
        return 0;
    }
}
