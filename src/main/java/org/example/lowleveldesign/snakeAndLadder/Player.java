package org.example.lowleveldesign.snakeAndLadder;

public class Player {
    private String name;

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    private int position;

    public Player(String name) {
        this.name = name;
        this.position = 0; // start at 0 or 1 depending on design
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
