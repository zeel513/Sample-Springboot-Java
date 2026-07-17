package com.example.demo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberOfIslandsSolverTest {

    private final NumberOfIslandsSolver solver = new NumberOfIslandsSolver();

    @Test
    void countsIslandsInTypicalGrid() {
        char[][] grid = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };

        assertEquals(3, solver.countIslands(grid));
    }

    @Test
    void returnsZeroForEmptyGrid() {
        assertEquals(0, solver.countIslands(new char[][] {}));
    }

    @Test
    void handlesSingleIsland() {
        char[][] grid = {
                {'1', '1'},
                {'1', '0'}
        };

        assertEquals(1, solver.countIslands(grid));
    }
}
