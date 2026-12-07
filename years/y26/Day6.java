package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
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
        System.out.println("Year 2026 day 6, part 1: " + solvePart1(txt));
        System.out.println("Year 2026 day 6, part 2 (Sample): " + solvePart2(sample));
        System.out.println("Year 2026 day 6, part 2: " + solvePart2(txt));
    }


    private static String[][] buildGrid(String input){
        /* Build adjacency map */
        Map<String, Set<String>> adjacent = new TreeMap<>();

        for (String line : input.split("\\R")){
            String[] parts = line.split("-");
            String node = parts[0].trim();

            adjacent.computeIfAbsent(node, n -> new HashSet<>());

            for (String neighbor : parts[1].split(",")){
                adjacent.get(node).add(neighbor.trim());
                adjacent.computeIfAbsent(neighbor.trim(), n -> new HashSet<>()).add(node);
            }
        }

        /* Find any corner */
        String anyCorner = findCorner(adjacent);

        List<String> topRow = new ArrayList<>();
        Set<String> placed = new HashSet<>();

        topRow.add(anyCorner);
        placed.add(anyCorner);


        /* Walk along until find next corner */
        while (true) { 
            String current = topRow.get(topRow.size()-1);
            for (String n : adjacent.get(current)){
                // Continue whilst having 3 neighbours (not corner)
                if (!placed.contains(n) && adjacent.get(n).size() <= 3){
                    topRow.add(n);
                    placed.add(n);
                    break;
                }
            }        

            String last = topRow.get(topRow.size()-1);
            if (adjacent.get(last).size() == 2){
                break;
            }
        }

        /* Create grid, copy topRow into row 0 */
        int columns = topRow.size();
        int rows = adjacent.size() / columns;   // This allows for rectangular as well!
        String[][] grid = new String[rows][columns];
        for (int col = 0; col < columns; col++){
            grid[0][col] = topRow.get(col);
        }

        /* Fill remaining row using only unused neighbor of cell above */
        for (int r = 1; r < rows; r++){
            for (int c = 0; c < columns; c++){
                String cellAbove = grid[r-1][c];

                for (String potential : adjacent.get(cellAbove)){
                    if (!placed.contains(potential)){
                        grid[r][c] = potential;
                        placed.add(potential);
                        break;
                    }
                }
            }
        }
        return grid;
    }

    private static Object solvePart1(String input) {
        String[][] grid = buildGrid(input);
        return grid[grid.length / 2][grid[0].length / 2];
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
        /* Need helper functions for:
        1. Finding ID and returning row
        2. Flipping grid
        3. Rotating grid.
        
        A total of 8 rotations would be made (4*90deg one way and likewise after flipping)*/

        String[][] originalGanstaGrid = buildGrid(input);

        String ID_1 = "1", ID_2 = "2", ID_3 = "3";
        int targetX1 = 47, targetY1 = 30,
            targetX2 = 29, targetY2 = 59,
            targetX3 = 56, targetY3 = 35;

        String targetID = "2026";

        return 0;
    }

    private static int[] findID(String id, String[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col].equals(id)){
                    return new int[]{row, col};
                }
            }
        }
        throw new IllegalStateException("ID not found: " + id);
    }

    private static String[][] flipGrid(String[][] grid){
        int rows = grid.length;
        int cols = grid[0].length;
        String[][] flippedGrid = new String[rows][cols];

        for (int row = 0; row < rows; row++){
            for (int col = 0; col < cols; col++){
                flippedGrid[row][cols-1-col] = grid[row][col];
            }
        }
        return flippedGrid;
    }

    private static String[][] rotateGrid(String[][] grid){
        int prevRows = grid.length;
        int prevCols = grid[0].length;
        String[][] rotatedGrid = new String[prevCols][prevRows];    // If a rectangle, # rows becomes amount of cols and vice versa. If same, nothing happens.

        for (int row = 0; row < prevCols; row++){
            for (int col = 0; col < prevRows; col++){
                rotatedGrid[col][prevRows-1-row] = grid[row][col];
            }
        }

        return rotatedGrid;
    }
}
