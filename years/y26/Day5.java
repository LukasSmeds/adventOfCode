package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;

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


    private static int pressButton(int currentVal, String button){
        if (button.contains("*")){

        } else if (button.contains("/")){

        } else if (button == "oct"){

        } else if (button == "bksp"){

        } else if (button.contains("->")){

        } else {
            if (currentVal == 0){
                return Integer.parseInt(button);
            } else {
                String val = Integer.toString(currentVal);
                val = val + button;
                return Integer.parseInt(val);
            }
        }
    }


    private static Object solvePart1(String input) {
        HashSet<Integer> distinctNmbrs = new HashSet<>();
        input = input.substring(1, input.length() - 1);
        String[] buttons = input.split("\\] \\[");
        for (String entry : buttons){
            System.out.println(entry);
        }


        return 0;
    }

    private static Object solvePart2(String input) {
        return 0;
    }
}
