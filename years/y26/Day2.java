package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {
    private final static char[] program = {'r','o','y','g','b','v'};
    public static void run() throws Exception {
        String p1 = Files.readString(Path.of("inputs/y26/day2-p1.txt")).trim();
        String p2 = Files.readString(Path.of("inputs/y26/day2-p1.txt")).trim();

        System.out.println("Year 2026 day 1, part 1: " + solvePart1(p1));
        System.out.println("Year 2026 day 1, part 2: " + solvePart2(p2));
    }

    private static Object solvePart1(String input) {
        int distance = 0;
        // char current = 'r';
        int i = 0;
        // int travelled = 0;

        for (char instr : input.toCharArray()){
            do {
                i = (i + 1) % 6;   
                distance++;
            } while (instr != program[i]);
        }
        return distance;
    }

    private static Object solvePart2(String input) {
        int[] characterAmount = new int[program.length];
        
        for (char instr : input.toCharArray()){
            for (int i = 0; i < 6; i++){
                if (instr == program[i]){
                    characterAmount[i]++;
                    break;
                }
            }
        }

        int distance = 0;
        int index = 0;
        for (int n = 0; n < input.length(); n++){
            // From instr 6 to 1 - furthest from current posistion
            for (int instr = 6; instr >= 1; instr--){
                int nextIndex = (index + instr) % 6;
                if (characterAmount[nextIndex] > 0){
                    characterAmount[nextIndex]--;
                    distance += instr;
                    index = nextIndex;
                    break;
                }
            }
        }
        return distance;
    }
}
