package com.tristack;

import java.util.List;

public class HanoiSolverTest {

    public static void main(String[] args) {

        HanoiSolver solver = new HanoiSolver();

        List<Move> moves = solver.solve(3);

        System.out.println("Total moves: " + moves.size());

        for (Move move : moves) {
            System.out.println(move);
        }
    }
}