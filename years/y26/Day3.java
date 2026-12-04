package years.y26;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day3 {
    // String[][] grid = null;
    
    public static void run() throws Exception {
        String txt = Files.readString(Path.of("inputs/y26/day3.txt")).trim();

        System.out.println("Year 2026 day 1, part 1: " + solvePart1(txt));
        System.out.println("Year 2026 day 1, part 2: " + solvePart2(txt));
    }

    // https://stackoverflow.com/questions/49562415/read-a-matrix-from-a-txt-and-store-it-in-a-2d-array-in-java
    // https://stackoverflow.com/questions/454908/split-java-string-by-new-line

    private static Object solvePart1(String input) {
        String[] lines = input.split("\\R");
        int rows = lines[0].length();
        int columns = lines[1].length();
        
        char[][] grid = new char[rows][columns];
        List<int[]> hashCoordinates = new ArrayList<>();

        for (int n = 0; n < rows; n++){
            grid[n] = lines[n].toCharArray();
            for (int c = 0; c < columns; c++){
                if (grid[n][c] == '#'){
                    hashCoordinates.add(new int[]{n,c});
                }
            }
        }

        int amountOfTrees = 0;

        for (int[] topLeft : hashCoordinates){
            for (int[] topRight : hashCoordinates){
                if (topLeft[0] == topRight[0] && topRight[1] > topLeft[1]){
                    int rowDistance = topRight[1] - topLeft[1];

                    if (topLeft[0] + rowDistance < rows 
                        && grid[topLeft[0] + rowDistance][topLeft[1]] == '#' 
                        && grid[topRight[0] + rowDistance][topRight[1]] == '#'){
                            amountOfTrees++;
                        }
                }
            }
        }

        return amountOfTrees;
    }

    private static Object solvePart2(String input) {
        String[] lines = input.split("\\R");
        int rows = lines[0].length();
        int columns = lines[1].length();
        
        char[][] grid = new char[rows][columns];
        List<int[]> hashCoordinates = new ArrayList<>();

        for (int n = 0; n < rows; n++){
            grid[n] = lines[n].toCharArray();
            for (int c = 0; c < columns; c++){
                if (grid[n][c] == '#'){
                    hashCoordinates.add(new int[]{n,c});
                }
            }
        }

        int amountOfSquares=0;

        for (int[] topLeft : hashCoordinates){
            // Calc. distanceDown & distanceRight to topRight
            int topLeftRow = topLeft[0];
            int topLeftCol = topLeft[1];
            
            for (int[] topRight : hashCoordinates){
                int topRightRow = topRight[0];
                int topRightCol = topRight[1];

                int distanceDown = topLeftRow - topRightRow;
                int distanceRight = topLeftCol - topRightCol;

                if (distanceDown >=1 && distanceRight >= 1){
                    int bottomRightRow = topRightRow + distanceRight;
                    int bottomRightCol = topRightCol - distanceDown;

                    int bottomLeftRow = topLeftRow + distanceRight;
                    int bottomLeftCol = topLeftCol - distanceDown;

                    boolean bottomRightInGrid = (bottomRightRow < rows 
                        && bottomRightCol < columns 
                        && bottomRightRow >= 0 
                        && bottomRightCol >= 0);
                    boolean bottomLeftInGrid = (bottomLeftCol < columns 
                        && bottomLeftRow < rows 
                        && bottomLeftRow >= 0
                        && bottomLeftCol >= 0);
                    
                    if (bottomRightInGrid && bottomLeftInGrid){
                        if (grid[bottomRightRow][bottomRightCol] == '#' && grid[bottomLeftRow][bottomLeftCol] == '#'){
                            amountOfSquares++;
                        }
                    }
                }
            }
        }

        return amountOfSquares;
    }
}
