package com.example.adventofcode;

import com.example.adventofcode.puzzles.DayOneSolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SolverService {
    private static final Logger logger = LoggerFactory.getLogger(SolverService.class);
    private final Map<Integer, Solver> solverMap = Map.of(
            1, new DayOneSolver()
    );

    public Solution solveDay(Integer day, byte[] input) {
        logger.info("Solving day {}", day);
        Solution solution = new Solution();
        solution.setPartOne(solverMap.get(day).solvePartOne(input));
        solution.setPartTwo(solverMap.get(day).solvePartTwo(input));

        return solution;
    }
}
