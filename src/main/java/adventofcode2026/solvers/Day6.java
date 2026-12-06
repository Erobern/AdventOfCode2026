package adventofcode2026.solvers;

import adventofcode2026.fileloaders.FileLoaders;
import adventofcode2026.utils.records.Coordinate2D;

import java.util.*;

public class Day6 {
    public static String Puzzle1(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        //parse the input
        Map<Integer, List<Integer>> idWiringMap = new HashMap<>();
        lines.forEach(line -> {
            List<String> split = Arrays.stream(line.split("-")).toList();
            idWiringMap.put(
                    Integer.parseInt(split.getFirst()),
                    Arrays.stream(split.getLast().split(",")).map(Integer::parseInt).toList());
        });

        Map<Integer, List<Integer>> updatedWiringMap = new HashMap<>(idWiringMap);

        // complete the full wiring map
        for (Map.Entry<Integer, List<Integer>> entry : idWiringMap.entrySet()) {
            for (Integer connection : entry.getValue()) {
                List<Integer> updatedList;
                if (updatedWiringMap.get(connection) != null) {
                    updatedList = new ArrayList<>(updatedWiringMap.get(connection));
                } else {
                    updatedList = new ArrayList<>();
                }
                updatedList.add(entry.getKey());
                updatedWiringMap.put(connection, updatedList.stream().distinct().toList());
            }
        }

        // find the middle
        Integer startingCorner = updatedWiringMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue().size() == 2)
                .findFirst()
                .map(Map.Entry::getKey).orElseThrow();

        List<Integer> exploredLights = new ArrayList<>();

        List<Integer> currentlyExploring = new ArrayList<>();
        currentlyExploring.add(startingCorner);
        List<Integer> nextExploring = new ArrayList<>();

        while (true) {
            for (Integer currentExplore : currentlyExploring) {
                exploredLights.add(currentExplore);

                if (updatedWiringMap.get(currentExplore).size() == 2 ||
                        updatedWiringMap.get(currentExplore).size() == 4) {
                    nextExploring.addAll(
                            updatedWiringMap.get(currentExplore).stream()
                                    .filter(nextExplore -> !exploredLights.contains(nextExplore))
                                    .filter(nextExplore -> !nextExploring.contains(nextExplore))
                                    .toList());
                } else {
                    // size 3 - start the row off right to make sure we generate the diagonal in order
                    List<Integer> getUpdatedWiringMap = new ArrayList<>(updatedWiringMap.get(currentExplore));

                    getUpdatedWiringMap.removeIf(exploredLights::contains);
                    getUpdatedWiringMap.removeIf(nextExploring::contains);

                    if (getUpdatedWiringMap.size() == 1) {

                        nextExploring.add(getUpdatedWiringMap.getFirst());
                    } else {

                        Integer hits = 0;
                        for (int check : currentlyExploring) {
                            if (updatedWiringMap.get(check).contains(getUpdatedWiringMap.getFirst())) {
                                hits++;
                            }
                        }

                        if (hits == 1) {
                            nextExploring.add(getUpdatedWiringMap.getFirst());
                            nextExploring.add(getUpdatedWiringMap.getLast());
                        } else {
                            nextExploring.add(getUpdatedWiringMap.getLast());
                            nextExploring.add(getUpdatedWiringMap.getFirst());
                        }
                    }

                }
            }

            Integer cornerCount = Math.toIntExact(updatedWiringMap.entrySet()
                    .stream()
                    .filter(entry -> nextExploring.contains(entry.getKey()))
                    .filter(entry -> entry.getValue().size() == 2)
                    .count());

            if (cornerCount == 2) {
                // we have built a diagonal
                // choose the middle item in the list
                return nextExploring.get(Math.floorDiv(nextExploring.size(), 2)).toString();
            } else {
                cornerCount = 0;
                currentlyExploring = new ArrayList<>(nextExploring);
                nextExploring.clear();
            }
        }
    }

    public static String Puzzle2(String input) {

        List<String> lines = FileLoaders.loadInputIntoStringList(input);

        //parse the input
        Map<Integer, List<Integer>> idWiringMap = new HashMap<>();
        lines.forEach(line -> {
            List<String> split = Arrays.stream(line.split("-")).toList();
            idWiringMap.put(
                    Integer.parseInt(split.getFirst()),
                    Arrays.stream(split.getLast().split(",")).map(Integer::parseInt).toList());
        });

        Map<Integer, List<Integer>> updatedWiringMap = new HashMap<>(idWiringMap);

        // complete the full wiring map
        for (Map.Entry<Integer, List<Integer>> entry : idWiringMap.entrySet()) {
            for (Integer connection : entry.getValue()) {
                List<Integer> updatedList;
                if (updatedWiringMap.get(connection) != null) {
                    updatedList = new ArrayList<>(updatedWiringMap.get(connection));
                } else {
                    updatedList = new ArrayList<>();
                }
                updatedList.add(entry.getKey());
                updatedWiringMap.put(connection, updatedList.stream().distinct().toList());
            }
        }

        Coordinate2D actualId1 = new Coordinate2D(47L, 30L);
        Coordinate2D actualId2 = new Coordinate2D(29L, 59L);
        Coordinate2D actualId3 = new Coordinate2D(56L, 35L);


        // find ID 2026
        List<Integer> startingCorners = updatedWiringMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue().size() == 2)
                .map(Map.Entry::getKey)
                .toList();

        for (Integer startingCorner : startingCorners) {

            List<Integer> exploredLights = new ArrayList<>();

            List<Integer> currentlyExploring = new ArrayList<>();
            currentlyExploring.add(startingCorner);
            List<Integer> nextExploring = new ArrayList<>();

            Map<Integer, Coordinate2D> coordinateMap = new HashMap<>();

            Long width = 0L;
            Long height = 0L;

            Boolean shrinking = false;

            while (!currentlyExploring.isEmpty()) {

                Long x = height;
                Long y = width;

                for (Integer currentExplore : currentlyExploring) {
                    exploredLights.add(currentExplore);
                    coordinateMap.put(currentExplore, new Coordinate2D(x, y));
                    x++;
                    y--;

                    if (updatedWiringMap.get(currentExplore).size() == 2 ||
                            updatedWiringMap.get(currentExplore).size() == 4) {
                        nextExploring.addAll(
                                updatedWiringMap.get(currentExplore).stream()
                                        .filter(nextExplore -> !exploredLights.contains(nextExplore))
                                        .filter(nextExplore -> !nextExploring.contains(nextExplore))
                                        .toList());
                    } else {
                        // size 3 - start the row off right to make sure we generate the diagonal in order
                        List<Integer> getUpdatedWiringMap = new ArrayList<>(updatedWiringMap.get(currentExplore));

                        getUpdatedWiringMap.removeIf(exploredLights::contains);
                        getUpdatedWiringMap.removeIf(nextExploring::contains);

                        if (getUpdatedWiringMap.size() == 1) {
                            nextExploring.add(getUpdatedWiringMap.getFirst());
                        } else if (getUpdatedWiringMap.isEmpty()) {
                            // no-op
                        } else {

                            Integer hits = 0;
                            for (int check : currentlyExploring) {
                                if (updatedWiringMap.get(check).contains(getUpdatedWiringMap.getFirst())) {
                                    hits++;
                                }
                            }

                            if (hits == 1) {
                                nextExploring.add(getUpdatedWiringMap.getFirst());
                                nextExploring.add(getUpdatedWiringMap.getLast());
                            } else {
                                nextExploring.add(getUpdatedWiringMap.getLast());
                                nextExploring.add(getUpdatedWiringMap.getFirst());
                            }
                        }

                    }
                }

                if (!shrinking) {
                    width++;
                    if (width == 40) {
                        shrinking = true;
                    }
                } else {
                    height++;
                }

                currentlyExploring = new ArrayList<>(nextExploring);
                nextExploring.clear();
            }

            // grid is built - get ID 1 offset
            Long offset1X = actualId1.x() - coordinateMap.get(1).x();
            Long offset1Y = actualId1.y() - coordinateMap.get(1).y();
            Long offset2X = actualId2.x() - coordinateMap.get(2).x();
            Long offset2Y = actualId2.y() - coordinateMap.get(2).y();
            Long offset3X = actualId3.x() - coordinateMap.get(3).x();
            Long offset3Y = actualId3.y() - coordinateMap.get(3).y();

            if (offset2Y.equals(offset3Y) && offset1Y.equals(offset2Y) &&
                    offset2X.equals(offset3X) && offset1X.equals(offset2X)) {
                return Long.sum(coordinateMap.get(2026).x(), offset2X) + "," + Long.sum(coordinateMap.get(2026).y(), offset2Y);
            }

            Map<Integer, Coordinate2D> flippedCoordinateMap = new HashMap<>();

            for (Map.Entry<Integer, Coordinate2D> integerCoordinate2DEntry : coordinateMap.entrySet()) {
                flippedCoordinateMap.put(integerCoordinate2DEntry.getKey(), new Coordinate2D(
                        integerCoordinate2DEntry.getValue().y(),
                        integerCoordinate2DEntry.getValue().x()
                ));
            }
            // flipped grid is built - get ID 1 offset
            offset1X = actualId1.x() - flippedCoordinateMap.get(1).x();
            offset1Y = actualId1.y() - flippedCoordinateMap.get(1).y();
            offset2X = actualId2.x() - flippedCoordinateMap.get(2).x();
            offset2Y = actualId2.y() - flippedCoordinateMap.get(2).y();
            offset3X = actualId3.x() - flippedCoordinateMap.get(3).x();
            offset3Y = actualId3.y() - flippedCoordinateMap.get(3).y();

            if (offset2Y.equals(offset3Y) && offset1Y.equals(offset2Y) &&
                    offset2X.equals(offset3X) && offset1X.equals(offset2X)) {
                return Long.sum(flippedCoordinateMap.get(2026).x(), offset2X) + "," + Long.sum(flippedCoordinateMap.get(2026).y(), offset2Y);
            }

        }

        return null;
    }
}