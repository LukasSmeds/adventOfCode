package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Day1 {
    public static void run() throws Exception {
        String p1 = Files.readString(Path.of("inputs/y26/day1-p1.txt")).trim();
        String p2 = Files.readString(Path.of("inputs/y26/day1-p1.txt")).trim();

        System.out.println("Year 2026 day 1, part 1: " + solvePart1(p1));
        System.out.println("Year 2026 day 1, part 2: " + solvePart2(p2));
    }

    private static Object solvePart1(String input) {
        
        Map<Integer, Integer> count = new HashMap<>();
        input.lines().forEach(line -> {
            int num = Integer.parseInt(line.trim());
            count.put(num, count.getOrDefault(num, 0) + 1);
        });

        PriorityQueue<Map.Entry<Integer, Integer>> q = new PriorityQueue<>((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        q.addAll(count.entrySet());

        int sum = 1;
        for (int i = 0; i < 3; i++){
            if (!q.isEmpty()) {
                sum *= q.poll().getKey();
            }
        }

        return sum;

    }

    private static Object solvePart2(String input) {
        Map<Integer, Integer> count = new HashMap<>();
        input.lines().forEach(line -> {
            int num = Integer.parseInt(line.trim());
            count.put(num, count.getOrDefault(num, 0) + 1);
        });

        PriorityQueue<Map.Entry<Integer, Integer>> q = new PriorityQueue<>((e1, e2) -> e1.getValue().compareTo(e2.getValue()));
        q.addAll(count.entrySet());

        int sum = 1;
        for (int i = 0; i < 3; i++){
            if (!q.isEmpty()) {
                sum *= q.poll().getKey();
            }
        }

        return sum;
    }
}
