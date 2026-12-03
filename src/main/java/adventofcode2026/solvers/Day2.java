package adventofcode2026.solvers;

import adventofcode2026.fileloaders.FileLoaders;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day2 {

    public static String Puzzle1(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        String programTape = lines.getFirst();
        String waypointSample = "roygbvroygbv";
        Integer runningTotal = 0;
        String currentPosition = "r";

        for (int i = 0; i < programTape.length(); i++) {
            String programInstruction = programTape.substring(i, i + 1);

            if (currentPosition.equals(programInstruction)) {
                runningTotal += 6;
                continue;
            }

            Integer indexOfCurrentPosition = waypointSample.indexOf(currentPosition);
            Integer indexOfProgramInstruction = waypointSample.substring(indexOfCurrentPosition).indexOf(programInstruction);

            runningTotal += (indexOfProgramInstruction);
            currentPosition = programInstruction;
        }
        return runningTotal.toString();
    }

    public static String Puzzle2(String input) {
        List<String> lines = FileLoaders.loadInputIntoStringList(input);
        String programTape = lines.getFirst();
        Long runningTotal = 1L;

        Map<String, Long> mapOfInstructionsAndCounts = Arrays.stream(programTape.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        for (String s : List.of("r", "v", "b", "g", "y", "o")) {
            if (mapOfInstructionsAndCounts.get(s) != null && mapOfInstructionsAndCounts.get(s) > 0) {
                runningTotal += 5L;
                mapOfInstructionsAndCounts.put(s, mapOfInstructionsAndCounts.get(s) - 1);

                runningTotal += mapOfInstructionsAndCounts.get(s) * 6;
                mapOfInstructionsAndCounts.put(s, 0L);
            } else {
                runningTotal--;
            }
        }

        return runningTotal.toString();
    }
}