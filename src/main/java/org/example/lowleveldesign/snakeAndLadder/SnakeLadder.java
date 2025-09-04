package org.example.lowleveldesign.snakeAndLadder;

import java.util.Queue;

public class SnakeLadder {
        private Board board;
        private Queue<Player> players;
        private Dice dice;
        private boolean isGameCompleted = false;
        private Moves gameHistory;
        public SnakeLadder(Board board, Queue<Player> players, Dice dice) {
            this.board = board;
            this.players = players;
            this.dice = dice;
        }

        public void startGame() {
            while (!isGameCompleted) {
                Player player = players.poll(); // dequeue

                int diceRoll = dice.roll();
                int newPos = player.getPosition() + diceRoll;

                if (newPos <= board.getSize()) {
                    newPos = board.getNextPosition(newPos);
                    player.setPosition(newPos);
                }

                System.out.println(player.getName() + " rolled " + diceRoll + " and moved to " + player.getPosition());

                if (player.getPosition() == board.getSize()) {
                    System.out.println(player.getName() + " has won!");
                    isGameCompleted = true;
                } else {
                    players.offer(player); // enqueue back
                }
            }
        }
    }
