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

    private static boolean hasQuestion(String toCheck){
        return toCheck.contains("?");
    }

    private static int findShortestTemplate(String input){
        int barcodeLength = input.length();

        for (int i = 1; i <= barcodeLength; i++){
            if (repeatingFits(input, i)){
                return i;
            }
        }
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
        input.lines().forEach(line -> {
            if (hasQuestion(line)){

            }
        });
    }

    private static Object solvePart2(String input) {
        return 0;
    }
}
