package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Day6 {
    public static void run() throws Exception {
        String txt = Files.readString(Path.of("inputs/y26/day6.txt")).trim();
        String sample = Files.readString(Path.of("inputs/y26/day6-sample.txt")).trim();

        System.out.println("Year 2026 day 6, part 1 (Sample): " + solvePart1(sample));
        //System.out.println("Year 2026 day 6, part 1: " + solvePart1(txt));
        System.out.println("Year 2026 day 6, part 2 (Sample): " + solvePart2(sample));
        System.out.println("Year 2026 day 6, part 2: " + solvePart2(txt));
    }


    private static String[][] buildGrid(String input){
        Map<String, Set<String>> adjacent = new TreeMap<>();

        for (String line : input.split("\\R")){
            String[] parts = line.split("-");
            String node = parts[0].trim();
            // Set<String> neighbors = new HashSet<>(Arrays.asList(parts[1].split(",")));
            
            adjacent.computeIfAbsent(node, n -> new HashSet<>());

            for (String neighbor : parts[1].split(",")){
                adjacent.get(node).add(neighbor.trim());
                adjacent.computeIfAbsent(neighbor.trim(), n -> new HashSet<>()).add(node);
            }
        }


        String anyCorner = findCorner(adjacent);

        
    }

    private static Object solvePart1(String input) {
        

        int sizeOfGrid = (int) Math.sqrt(adjacent.size());
        int rows = sizeOfGrid; 
        int cols = sizeOfGrid;

        List<String>[][] grid = new List[rows+1][cols+1];
        int i = 0;

        /* for (Map.Entry<String, Set<String>> entry : adjacent.entrySet()) {
            String key = entry.getKey();
            Set<String> connections = entry.getValue();
        } */
        return 0;
    }

    private static String findCorner(Map<String, Set<String>> adjacencyMap){
        for (Map.Entry<String, Set<String>> entry : adjacencyMap.entrySet()) {
            if (entry.getValue().size() == 2){
                return entry.getKey();
            }
        }
        return "No corners!";
    }

    private static Object solvePart2(String input) {
        return 0;
    }
}
