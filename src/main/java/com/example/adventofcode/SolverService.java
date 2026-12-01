package com.example.adventofcode;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SolverService {
    Map<Integer, Solver> solverMap = new HashMap<>();

    public Solution solveDay(Integer day, byte[] input) {
        Solution solution = new Solution();
        return solution;
    }
}
