package org.example.lowleveldesign.snakeAndLadder;

import java.util.Map;

public class Board {
    private int size; // 100 for 10x10
    private Map<Integer, Integer> snakeAndLadder;

    public Board(int size, Map<Integer, Integer> snakeAndLadder) {
        this.size = size;
        this.snakeAndLadder = snakeAndLadder;
    }

    public int getNextPosition(int currentPosition) {
        return snakeAndLadder.getOrDefault(currentPosition, currentPosition);
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
