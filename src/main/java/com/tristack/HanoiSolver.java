package com.tristack;

import java.util.ArrayList;
import java.util.List;

public class HanoiSolver {
    
    private List<Move> solution;

    public HanoiSolver() {
        solution = new ArrayList<>();
    }

    public List<Move> solve(int disk_Count) {
        
        solution.clear();
        solve_Recursive(disk_Count, 0, 2, 1);

        return solution;
    }

    private void solve_Recursive(int n, int from, int to, int auxiliary) {

        if (n ==1) {
            solution.add(new Move (from, to, 1));
            return;
        }

        solve_Recursive(n-1, from, auxiliary, to);

        solution.add(new Move(from, to, n));

        solve_Recursive(n-1, auxiliary, to , from);
    }
}
