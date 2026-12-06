package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Day6 {
    public static void run() throws Exception {
        String txt = Files.readString(Path.of("inputs/y26/day6.txt")).trim();
        String sample = Files.readString(Path.of("inputs/y26/day6-sample.txt")).trim();

        System.out.println("Year 2026 day 6, part 1 (Sample): " + solvePart1(sample));
        //System.out.println("Year 2026 day 6, part 1: " + solvePart1(txt));
        System.out.println("Year 2026 day 6, part 2 (Sample): " + solvePart2(sample));
        System.out.println("Year 2026 day 6, part 2: " + solvePart2(txt));
    }

    private static Object solvePart1(String input) {
        Map<String, Set<String>> adjacent = new HashMap<>();

        for (String line : input.split("\\R")){
            String[] parts = line.split("-");
            for (String s : parts){
                System.out.println(s);
            }
        }
        return 0;
    }

    private static Object solvePart2(String input) {
        return 0;
    }
}
