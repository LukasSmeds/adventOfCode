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
            button = button.replace("*", "");
            return currentVal * Integer.parseInt(button);
        } else if (button.contains("/")){
            button = button.replace("/", "");
            return (int) currentVal / Integer.parseInt(button);
        } else if (button.equals("oct")){
            String val = Integer.toOctalString(currentVal);
            return Integer.parseInt(val);
        } else if (button.equals("bksp")){
            return (int) currentVal / 10;
        } else if (button.contains("->")){
            String[] parts = button.split("->");
            String val = Integer.toString(currentVal).replace(parts[0], parts[1]);
            return Integer.parseInt(val);
        } else {
            if (currentVal == 0){
                return Integer.parseInt(button);
            } else {
                String val = Integer.toString(currentVal);
                val = val + button;
                return Integer.parseInt(val);
            }
        }
        //return currentVal;
    }


    private static Object solvePart1(String input) {
        HashSet<Integer> distinctNmbrs = new HashSet<>();
        input = input.substring(1, input.length() - 1).trim();
        String[] buttons = input.split("\\] \\[");
        /* for (String entry : buttons){
            System.out.println(entry);
        }

        System.out.println("CHECK: " + (int) 9/10); */

        distinctNmbrs.add(0);

        for (int press = 1; press <= 3; press++){
            for (int value : new HashSet<>(distinctNmbrs)){
                for (String button : buttons){
                    distinctNmbrs.add(pressButton(value, button));
                }
            }
        }

        int sum = 0;
        for (int entry : distinctNmbrs){
            sum += entry;
        }
        return sum;
    }

    private static Object solvePart2(String input) {
        HashSet<Integer> distinctNmbrs = new HashSet<>();
        input = input.substring(1, input.length() - 1).trim();
        String[] buttons = input.split("\\] \\[");

        distinctNmbrs.add(0);

        for (int press = 0; press < buttons.length -1; press++){
            for (int value : new HashSet<>(distinctNmbrs)){
                for (String button : buttons){
                    int potentialValue = pressButton2(value, button);
                    if (potentialValue <= 9999){
                        distinctNmbrs.add(potentialValue);
                    }
                }
            }
        }

        int sum = 0;
        for (int entry : distinctNmbrs){
            sum += entry;
        }
        return sum;
    }

    private static int pressButton2(int currentVal, String button){
        if (button.contains("*")){
            button = button.replace("*", "");
            int returnVal = currentVal * Integer.parseInt(button);
            return (returnVal > 9999) ? currentVal : returnVal;
        } else if (button.contains("/")){
            button = button.replace("/", "");
            return (int) currentVal / Integer.parseInt(button);
        } else if (button.equals("oct")){
            String val = Integer.toOctalString(currentVal);
            return Integer.parseInt(val);
        } else if (button.equals("bksp")){
            return (int) currentVal / 10;
        } else if (button.contains("->")){
            String[] parts = button.split("->");
            String val = Integer.toString(currentVal).replace(parts[0], parts[1]);
            return Integer.parseInt(val);
        } else {
            if (currentVal == 0){
                return Integer.parseInt(button);
            } else {
                String val = Integer.toString(currentVal);
                val = val + button;
                return Integer.parseInt(val);
            }
        }
        //return currentVal;
    }
}
