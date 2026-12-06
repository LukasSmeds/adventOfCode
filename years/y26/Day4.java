package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;

public class Day4 {
    public static void run() throws Exception {
        String txt = Files.readString(Path.of("inputs/y26/day4.txt")).trim();
        String sample = Files.readString(Path.of("inputs/y26/day4-sample.txt")).trim();

        System.out.println("Year 2026 day 4, part 1 (Sample): " + solvePart1(sample));
        System.out.println("Year 2026 day 4, part 1: " + solvePart1(txt));
        System.out.println("Year 2026 day 4, part 2 (Sample): " + solvePart2(sample));
        System.out.println("Year 2026 day 4, part 2: " + solvePart2(txt));
    }

    private static int findShortestTemplate(String input){
        for (int i = 1; i <= input.length(); i++){
            if (repeatingFits(input, i)){
                return i;
            }
        }
        return input.length();
    }

    private static boolean repeatingFits(String barcode, int templateLength){
        char[] templates = new char[templateLength];

        for (int charIdx = 0; charIdx < barcode.length(); charIdx++){
            char currentColor = barcode.charAt(charIdx);

            if (currentColor == '?'){
                continue;
            }

            int templateIndex = charIdx % templateLength;
            char templateColor = templates[templateIndex];

            if (templateColor == 0){
                templates[templateIndex] = currentColor; // First time -> lock
            } else if (templateColor != currentColor) {
                return false;
            }
        }
        return true;
    }

    private static Object solvePart1(String input) {
        int instrCount = 0;
        for (String line : input.split("\\R")){
            instrCount += findShortestTemplate(line);
        }
        return instrCount;
    }

    private static Object solvePart2(String input) {
        StringBuilder sb = new StringBuilder();
        
        for (String line : input.split("\\R")){
            sb.append(line);
        }

        return findShortestTemplate(sb.toString());
    }
}
