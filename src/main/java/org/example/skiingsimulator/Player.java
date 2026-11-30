package org.example.skiingsimulator;

public class Player {
    private static final int TRACK_WIDTH = 5;
    private static final int STARTING_HEALTH = 100;
    private static final int STARTING_POSITION = 2;

    private int position;
    private int health;
    private int score;

    public Player() {
        this.position = STARTING_POSITION;
        this.health = STARTING_HEALTH;
        this.score = 0;
    }


    public void moveRight() {
        if (position < TRACK_WIDTH - 1) {
            position++;
        }
    }

    public void moveLeft() {
        if(position > 0) {
            position--;
        }
    }

    public void takeDamage(int damage) {
        if (damage > 0) {
            health = Math.max(0, health - damage);
        }
    }

    public void collectBonus(int points) {
        if (points > 0) {
            score += points;
        }
    }


    public int getPosition() {
        return position;
    }

    public int getHealth() {
        return health;
    }

    public int getScore() {
        return score;
    }
}
