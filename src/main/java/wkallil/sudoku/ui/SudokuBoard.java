package wkallil.sudoku.ui;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SudokuBoard {

    private final int[][] board = new int[9][9];
    private final int[][] initial = new int[9][9];

    public void generate() {
        clearBoard();
        fillBoard(0, 0);
        copyToInitial();

        removeNumbers(40);
    }

    private void removeNumbers(int count) {
        Random random = new Random();

        while (count > 0) {
            int row = random.nextInt(9);
            int col = random.nextInt(9);

            if (board[row][col] != 0) {
                board[row][col] = 0;
                initial[row][col] = 0;
                count--;
            }
        }
    }

    private void copyToInitial() {
        for (int i = 0; i < 9; i++) {
            System.arraycopy(board[i], 0, initial[i], 0, 9);
        }
    }

    private boolean fillBoard(int row, int col) {

        if (row == 9)
            return true;

        int nextRow = (col == 8) ? row + 1 : row;
        int nextCol = (col + 1) % 9;

        int[] numbers = shuffledNumbers();

        for (int num : numbers) {
            if (isSafe(row, col, num)) {
                board[row][col] = num;

                if (fillBoard(nextRow, nextCol)) {
                    return true;
                }

                board[row][col] = 0;
            }
        }

        return false;
    }

    private boolean isSafe(int row, int col, int num) {
        for (int c = 0; c < 9; c++) {
            if (board[row][c] == num)
                return false;
        }

        for (int r = 0; r < 9; r++) {
            if (board[r][col] == num)
                return false;
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if (board[r][c] == num)
                    return false;
            }
        }

        return true;
    }

    private int[] shuffledNumbers() {
        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= 9; i++)
            nums.add(i);
        Collections.shuffle(nums);

        return nums.stream().mapToInt(i -> i).toArray();
    }

    private void clearBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = 0;
            }
        }
    }

    public void reset() {
        for (int i = 0; i < board.length; i++) {
            System.arraycopy(initial[i], 0, board[i], 0, 9);
        }
    }

    public int getValue(int row, int col) {
        return board[row][col];
    }

    public void setValue(int row, int col, int value) {
        if (initial[row][col] == 0) {
            board[row][col] = value;
        }
    }

    public boolean isInvalid(int row, int col) {
        int value = board[row][col];
        if (value == 0)
            return false;

        for (int c = 0; c < 9; c++) {
            if (c != col && board[row][c] == value)
                return true;

        }

        for (int r = 0; r < 9; r++) {
            if (r != row && board[r][col] == value)
                return true;
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if ((r != row || c != col) && board[r][c] == value)
                    return true;
            }
        }

        return false;
    }

}
