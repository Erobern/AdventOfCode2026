package adventofcode2026.solvers;

import adventofcode2026.fileloaders.FileLoaders;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day5 {
    public static String Puzzle1(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        List<String> buttons = Arrays.stream(lines.getFirst().split(" "))
                .map(s -> s.replace("[", ""))
                .map(s -> s.replace("]", ""))
                .toList();

        List<Long> startingList = new ArrayList<>();
        startingList.add(0L);
        List<Long> nextList = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            for (Long startingValue : startingList) {
                for (String button : buttons) {
                    nextList.add(pressButton(startingValue, button));
                }
            }

            startingList = new ArrayList<>(nextList.stream().distinct().toList());
            nextList = new ArrayList<>();
        }

        return startingList.stream().distinct().reduce(0L, Long::sum).toString();
    }

    private static Long pressButton(Long startingValue, String button) {
        if (button.contains("*")) {
            if (startingValue == 0L) {
                return 0L;
            }
            button = button.replace("*", "");
            return startingValue * Long.parseLong(button);
        } else if (button.contains("/")) {
            if (startingValue == 0L) {
                return 0L;
            }
            button = button.replace("/", "");
            return Math.floorDiv(startingValue, Long.parseLong(button));
        } else if (button.contains("->")) {
            List<String> splits = List.of(button.split("->"));
            return Long.parseLong(startingValue.toString().replace(splits.getFirst(), splits.getLast()));
        } else if (button.contains("bksp")) {
            if (startingValue == 0L) {
                return 0L;
            }
            String result = startingValue.toString().substring(0, startingValue.toString().length() - 1);
            if (result.isEmpty()) {
                return 0L;
            }
            return Long.parseLong(result);
        } else if (button.contains("oct")) {
            if (startingValue == 0L) {
                return 0L;
            }
            return Long.parseLong(Long.toOctalString(startingValue));
        } else {
            return Long.parseLong(startingValue.toString().concat(button));
        }
    }

    public static String Puzzle2(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        List<String> buttons = Arrays.stream(lines.getFirst().split(" "))
                .map(s -> s.replace("[", ""))
                .map(s -> s.replace("]", ""))
                .toList();

        List<Long> startingList = new ArrayList<>();
        startingList.add(0L);
        List<Long> nextList = new ArrayList<>();

        Boolean doAnotherRound = true;
        while (doAnotherRound) {
            for (Long startingValue : startingList) {
                for (String button : buttons) {
                    nextList.add(pressButtonV2(startingValue, button));
                }
            }

            if (nextList.stream().distinct().count() == startingList.stream().distinct().count()) {
                doAnotherRound = false;
            }

            startingList = new ArrayList<>(nextList.stream().distinct().toList());
            nextList = new ArrayList<>();
        }

        return startingList.stream().distinct().reduce(0L, Long::sum).toString();
    }

    private static Long pressButtonV2(Long startingValue, String button) {
        if (button.contains("*")) {
            if (startingValue == 0L) {
                return 0L;
            }
            button = button.replace("*", "");
            Long result = startingValue * Long.parseLong(button);
            if (result.toString().length() > 4) {
                return startingValue;
            } else {
                return result;
            }
        } else if (button.contains("/")) {
            if (startingValue == 0L) {
                return 0L;
            }
            button = button.replace("/", "");
            Long result = Math.floorDiv(startingValue, Long.parseLong(button));
            if (result.toString().length() > 4) {
                return startingValue;
            } else {
                return result;
            }
        } else if (button.contains("->")) {
            List<String> splits = List.of(button.split("->"));
            return Long.parseLong(startingValue.toString().replace(splits.getFirst(), splits.getLast()));
        } else if (button.contains("bksp")) {
            if (startingValue == 0L) {
                return 0L;
            }
            String result = startingValue.toString().substring(0, startingValue.toString().length() - 1);
            if (result.isEmpty()) {
                return 0L;
            }
            return Long.parseLong(result);
        } else if (button.contains("oct")) {
            if (startingValue == 0L) {
                return 0L;
            }
            Long result = Long.parseLong(Long.toOctalString(startingValue));
            if (result.toString().length() > 4) {
                return startingValue;
            } else {
                return result;
            }
        } else {
            Long result = Long.parseLong(startingValue.toString().concat(button));
            if (result.toString().length() > 4) {
                return startingValue;
            } else {
                return result;
            }
        }
    }
}