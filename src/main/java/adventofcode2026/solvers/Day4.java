package adventofcode2026.solvers;

import adventofcode2026.fileloaders.FileLoaders;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day4 {
    public static String Puzzle1(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        Integer runningTotal = 0;

        for (String barcode : lines) {
            // analyze the barcode
            Integer unknownTotal = Math.toIntExact(Arrays.stream(barcode.split("")).filter(s -> s.equals("?")).count());
            List<String> knownInstructions = Arrays.stream(barcode.split("")).filter(s -> !s.equals("?")).distinct().toList();

            // easy cases
            if (unknownTotal == barcode.length() || knownInstructions.size() == 1) {
                // all ? or all ? with only one other symbol.  1 press
                runningTotal++;
                continue;
            }

            if (unknownTotal == 0) {
                // no unknown characters - test for smallest repeat
                for (int i = 1; i <= barcode.length(); i++) {
                    String candidate = barcode.substring(0, i).repeat(barcode.length());
                    if (candidate.contains(barcode)) {
                        runningTotal += i;
                        break;
                    }
                }
                continue;
            }

            List<String> stringsToTest = new ArrayList<>();
            List<String> nextStringsToTest = new ArrayList<>();

            if (barcode.charAt(0) != '?') {
                stringsToTest.add(barcode.substring(0, 1));
            } else {
                stringsToTest.addAll(knownInstructions);
            }

            Boolean solutionFound = false;
            // multiple characters - test for smallest repeat
            for (int i = 1; i <= barcode.length(); i++) {

                if (i == barcode.length()) {
                    runningTotal += i;
                    break;
                }

                if (i != 1) {
                    if (barcode.charAt(i - 1) != '?') {
                        int finalI = i;
                        stringsToTest.addAll(nextStringsToTest.stream().map(s -> s.concat(barcode.substring(finalI - 1, finalI))).toList());
                    } else {
                        for (String known : knownInstructions) {
                            stringsToTest.addAll(nextStringsToTest.stream().map(s -> s.concat(known)).toList());
                        }
                    }
                }

                for (String s : stringsToTest) {
                    if (isCandidateValid(s, barcode)) {
                        nextStringsToTest.add(s);
                    }

                    String candidate = s.repeat(barcode.length());

                    if (isCandidateValid(candidate, barcode)) {
                        runningTotal += i;
                        solutionFound = true;
                        break;
                    }
                }

                if (solutionFound) {
                    break;
                }

                nextStringsToTest.clear();
                nextStringsToTest.addAll(stringsToTest);
                stringsToTest.clear();
            }
        }

        return runningTotal.toString();
    }

    private static boolean isCandidateValid(String candidate, String barcode) {
        for (int i = 0; i < barcode.length() && i < candidate.length(); i++) {
            if (barcode.charAt(i) == '?') {
                continue;
            }
            if (candidate.charAt(i) != barcode.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static String Puzzle2(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        String barcode = lines.stream().reduce("", String::concat);

        Integer runningTotal = 0;

        for (int i = 1; i <= barcode.length(); i++) {
            String candidate = barcode.substring(0, i);
            if (Math.toIntExact(Arrays.stream(candidate.split("")).filter(s -> s.equals("?")).count()) == candidate.length()) {
                continue;
            }
            if (isCandidateValidPart2(candidate, barcode)) {
                runningTotal += i;
                break;
            }
        }
        
        return runningTotal.toString();
    }

    private static boolean isCandidateValidPart2(String candidate, String barcode) {
        for (int i = 0; i < candidate.length(); i++) {
            if (candidate.charAt(i) != '?' && barcode.charAt(i) != '?') {
                if (candidate.charAt(i) != barcode.charAt(i)) {
                    return false;
                }
            }
            if (candidate.charAt(i) == '?' && barcode.charAt(i) != '?') {
                StringBuilder sb = new StringBuilder(candidate);
                sb.setCharAt(i, barcode.charAt(i));
                candidate = sb.toString();
            }
        }

        candidate = candidate.repeat(Math.ceilDiv(barcode.length(), candidate.length()));

        for (int i = 0; i < barcode.length(); i++) {
            if (candidate.charAt(i) != '?' && barcode.charAt(i) != '?') {
                if (candidate.charAt(i) != barcode.charAt(i)) {
                    return false;
                }
            }
        }
        return true;
    }
}