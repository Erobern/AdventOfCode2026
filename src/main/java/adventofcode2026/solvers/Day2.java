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
        String updatedProgramTape = programTape;
        String waypointSample = "roygbv";
        Long runningTotal = 0L;

        Map<String, Long> mapOfInstructionsAndCounts = Arrays.stream(programTape.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        // r's
        runningTotal += mapOfInstructionsAndCounts.get("r") * 6;
        mapOfInstructionsAndCounts.put("r", 0L);

        // v's?
        if (mapOfInstructionsAndCounts.get("v") != null && mapOfInstructionsAndCounts.get("v") > 0) {
            runningTotal += 5L;
            mapOfInstructionsAndCounts.put("v", mapOfInstructionsAndCounts.get("v") - 1);

            runningTotal += mapOfInstructionsAndCounts.get("v") * 6;
            mapOfInstructionsAndCounts.put("v", 0L);
        } else {
            runningTotal--;
        }

        // b's?
        if (mapOfInstructionsAndCounts.get("b") != null && mapOfInstructionsAndCounts.get("b") > 0) {
            runningTotal += 5L;
            mapOfInstructionsAndCounts.put("b", mapOfInstructionsAndCounts.get("b") - 1);

            runningTotal += mapOfInstructionsAndCounts.get("b") * 6;
            mapOfInstructionsAndCounts.put("b", 0L);
        } else {
            runningTotal--;
        }

        // g's?
        if (mapOfInstructionsAndCounts.get("g") != null && mapOfInstructionsAndCounts.get("g") > 0) {
            runningTotal += 5L;
            mapOfInstructionsAndCounts.put("g", mapOfInstructionsAndCounts.get("g") - 1);

            runningTotal += mapOfInstructionsAndCounts.get("g") * 6;
            mapOfInstructionsAndCounts.put("g", 0L);
        } else {
            runningTotal--;
        }

        // y's?
        if (mapOfInstructionsAndCounts.get("y") != null && mapOfInstructionsAndCounts.get("y") > 0) {
            runningTotal += 5L;
            mapOfInstructionsAndCounts.put("y", mapOfInstructionsAndCounts.get("y") - 1);

            runningTotal += mapOfInstructionsAndCounts.get("y") * 6;
            mapOfInstructionsAndCounts.put("y", 0L);
        } else {
            runningTotal--;
        }

        // o's?
        if (mapOfInstructionsAndCounts.get("o") != null && mapOfInstructionsAndCounts.get("o") > 0) {
            runningTotal += 5L;
            mapOfInstructionsAndCounts.put("o", mapOfInstructionsAndCounts.get("o") - 1);

            runningTotal += mapOfInstructionsAndCounts.get("o") * 6;
            mapOfInstructionsAndCounts.put("o", 0L);
        } else {
            runningTotal--;
        }

        return runningTotal.toString();
    }
}