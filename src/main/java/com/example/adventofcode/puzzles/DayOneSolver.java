package com.example.adventofcode.puzzles;

import com.example.adventofcode.Solver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Comparator;
import java.util.Map;
import java.util.function.IntBinaryOperator;
import java.util.stream.Collectors;

public class DayOneSolver implements Solver {
    private static final Logger logger = LoggerFactory.getLogger(DayOneSolver.class);

    @Override
    public Integer solvePartOne(byte[] input) {
        logger.info("Solving Part One");
        String inputString = new String(input);
        Map<String, Long> counts = inputString
                .lines()
                .collect(Collectors.groupingBy(val -> val, Collectors.counting()));

        return counts.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::parseInt)
                .reduce((first, second) -> first * second)
                .orElse(null);
    }

    @Override
    public Integer solvePartTwo(byte[] input) {
        logger.info("Solving Part Two");
        return null;
    }
}
