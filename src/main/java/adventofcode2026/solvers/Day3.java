package adventofcode2026.solvers;

import adventofcode2026.fileloaders.FileLoaders;

import java.util.List;

public class Day3 {
    public static String Puzzle1(String input) {
        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        String[][] grid = new String[lines.size()][lines.getFirst().length()];
        Integer maxSquareSize = lines.getFirst().length();
        Integer squareCounter = 0;

        for (int i = 0; i < lines.size(); i++) {
            for (int j = 0; j < lines.getFirst().length(); j++) {
                grid[i][j] = lines.get(i).substring(j, j + 1);
            }
        }

        for (int squareWidth = 1; squareWidth <= maxSquareSize; squareWidth++) {
            for (int i = 0; i < maxSquareSize - squareWidth; i++) {
                for (int j = 0; j < maxSquareSize - squareWidth; j++) {
                    // test if there's a square here
                    if (grid[i][j].equals("#") &&
                            grid[i + squareWidth][j].equals("#") &&
                            grid[i][j + squareWidth].equals("#") &&
                            grid[i + squareWidth][j + squareWidth].equals("#")) {
                        squareCounter++;
                    }
                }
            }
        }
        return squareCounter.toString();
    }

    public static String Puzzle2(String input) {
        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        String[][] grid = new String[lines.size()][lines.getFirst().length()];
        Integer maxSquareSize = lines.getFirst().length();
        Integer squareCounter = 0;

        for (int i = 0; i < lines.size(); i++) {
            for (int j = 0; j < lines.getFirst().length(); j++) {
                grid[i][j] = lines.get(i).substring(j, j + 1);
            }
        }

        for (int squareWidth = 1; squareWidth <= maxSquareSize; squareWidth++) {
            for (int i = 0; i < maxSquareSize - squareWidth; i++) {
                for (int j = 0; j < maxSquareSize - squareWidth; j++) {
                    // test if there's a right aligned square here
                    if (grid[i][j].equals("#") &&
                            grid[i + squareWidth][j].equals("#") &&
                            grid[i][j + squareWidth].equals("#") &&
                            grid[i + squareWidth][j + squareWidth].equals("#")) {
                        squareCounter++;
                    }

                    if (squareWidth > 1) {
                        // test for any rotated squares
                        for (int offset = 1; offset < squareWidth; offset++) {
                            if (grid[i + offset][j].equals("#") &&
                                    grid[i + squareWidth][j + offset].equals("#") &&
                                    grid[i][j + squareWidth - offset].equals("#") &&
                                    grid[i + squareWidth - offset][j + squareWidth].equals("#")) {
                                squareCounter++;
                            }
                        }
                    }
                }
            }
        }
        return squareCounter.toString();
    }
}