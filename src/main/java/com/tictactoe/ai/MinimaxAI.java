package com.tictactoe.ai;

public class MinimaxAI {

    private char aiPlayer;
    private char humanPlayer;

    public MinimaxAI(char aiPlayer, char humanPlayer) {
        this.aiPlayer = aiPlayer;
        this.humanPlayer = humanPlayer;
    }

    public int getBestMove(char[] board) {
        int bestScore = Integer.MIN_VALUE;
        int move = -1;

        for (int i = 0; i < 9; i++) {
            if (board[i] == ' ') {
                board[i] = aiPlayer;
                int score = minimax(board, 0, false);
                board[i] = ' ';
                
                if (score > bestScore) {
                    bestScore = score;
                    move = i;
                }
            }
        }
        return move;
    }

    private int minimax(char[] board, int depth, boolean isMaximizing) {
        int result = checkWinner(board);
        if (result == 10) return 10 - depth;
        if (result == -10) return -10 + depth;
        if (result == 0) return 0;

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == ' ') {
                    board[i] = aiPlayer;
                    int score = minimax(board, depth + 1, false);
                    board[i] = ' ';
                    bestScore = Math.max(score, bestScore);
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == ' ') {
                    board[i] = humanPlayer;
                    int score = minimax(board, depth + 1, true);
                    board[i] = ' ';
                    bestScore = Math.min(score, bestScore);
                }
            }
            return bestScore;
        }
    }

    /**
     * @return 10 if AI wins, -10 if human wins, 0 if draw, -2 if game continues
     */
    private int checkWinner(char[] board) {
        int[][] winConditions = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // cols
            {0, 4, 8}, {2, 4, 6}             // diagonals
        };

        for (int[] condition : winConditions) {
            if (board[condition[0]] != ' ' &&
                board[condition[0]] == board[condition[1]] &&
                board[condition[1]] == board[condition[2]]) {
                
                if (board[condition[0]] == aiPlayer) {
                    return 10;
                } else {
                    return -10;
                }
            }
        }

        for (int i = 0; i < 9; i++) {
            if (board[i] == ' ') {
                return -2; // Game not over
            }
        }

        return 0; // Draw
    }
}
