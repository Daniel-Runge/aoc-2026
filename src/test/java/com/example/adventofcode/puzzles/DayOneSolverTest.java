package com.example.adventofcode.puzzles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DayOneSolverTest {

    @Test
    void solvePartOne() {
        DayOneSolver solver = new DayOneSolver();
        byte[] input = "57\n57\n55\n57\n76\n78\n57\n45\n43\n78\n43\n76\n43\n78\n57\n45\n57\n76\n43\n43\n76".getBytes();
        assertEquals(186276, solver.solvePartOne(input));
    }

    @Test
    void solvePartTwo() {
    }
}