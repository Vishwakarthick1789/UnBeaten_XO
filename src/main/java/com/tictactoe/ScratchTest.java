package com.tictactoe;
import com.tictactoe.ai.MinimaxAI;

public class ScratchTest {
    public static void main(String[] args) {
        char[] board = new char[]{' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
        MinimaxAI ai = new MinimaxAI('O', 'X');
        System.out.println("Testing AI...");
        long start = System.currentTimeMillis();
        int best = ai.getBestMove(board);
        System.out.println("Best move: " + best + " in " + (System.currentTimeMillis() - start) + "ms");
    }
}
