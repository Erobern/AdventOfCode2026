package adventofcode2026.solvers;

import adventofcode2026.fileloaders.FileLoaders;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 {
    public static String Puzzle1(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        List<Long> ids = lines.stream().map(Long::parseLong).toList();

        Map<Long, Long> groupedIds = ids.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        List<Long> sortedCounts = groupedIds.values().stream().sorted().toList().reversed().stream().limit(3).toList();

        Long result = 1L;

        for (Long id : groupedIds.keySet()) {
            if (sortedCounts.contains(groupedIds.get(id))) {
                result *= id;
            }
        }
        return result.toString();
    }

    public static String Puzzle2(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        List<Long> ids = lines.stream().map(Long::parseLong).toList();

        Map<Long, Long> groupedIds = ids.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        List<Long> sortedCounts = groupedIds.values().stream().sorted().toList().stream().limit(3).toList();

        Long result = 1L;

        for (Long id : groupedIds.keySet()) {
            if (sortedCounts.contains(groupedIds.get(id))) {
                result *= id;
            }
        }
        return result.toString();
    }
}