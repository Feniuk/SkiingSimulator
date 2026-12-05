package org.example.skiingsimulator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Mountain {
    private static final int ROWS = 10;
    private static final int COLUMNS = 5;
    private static final int SLOPE_LENGTH = 3000;
    private static final int STAR_CHANCE = 5;

    private final char[][] grid;
    private final ArrayList<MountainObject> objects;
    private final Random random;
    private final Difficulty difficulty;

    private int distanceTravelled;

    public Mountain(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.grid = new char[ROWS][COLUMNS];
        this.objects = new ArrayList<>();
        this.random = new Random();
        this.distanceTravelled = 0;

        for (int row = 0; row < ROWS; row++) {
            generateRow(row);
        }
        updateGrid();
    }

    private void generateRow(int row) {
        for (int column = 0; column < COLUMNS; column++) {
            generateObject(row, column);
        }
    }

    private void generateObject(int row, int column) {
        int rndNum = random.nextInt(100);
        int treeChance;
        int rockChance;

        switch (difficulty) {
            case EASY:
                treeChance = 10;
                rockChance = 5;
                break;
            case MEDIUM:
                treeChance = 15;
                rockChance = 10;
                break;
            case HARD:
                treeChance = 20;
                rockChance = 15;
                break;
            default:
                throw new IllegalStateException("Unknown difficulty");
        }
        if (rndNum < treeChance) {
            objects.add(new Tree(row, column));
        } else if (rndNum < treeChance + rockChance) {
            objects.add(new Rock(row, column));
        } else if (rndNum < treeChance + rockChance + STAR_CHANCE) {
            objects.add(new Bonus(row, column, difficulty.getStarBonusPoints()));
        }
    }

    public void scroll () {
        for (MountainObject obj: objects) {
            obj.moveDownHill();
        }
        // Move objects outside visible region
        for (int i = objects.size() - 1; i >= 0; i--) {
            MountainObject obj = objects.get(i);
            if (obj.getRow() >= ROWS) {
                objects.remove(i);
            }
        }
        generateRow(0);
        updateGrid();
    }

    public void collisionHandle(Player p, int playerRow) {
        for (int i = objects.size() - 1; i >= 0; i--) {
            MountainObject obj = objects.get(i);
            if (obj.getRow() == playerRow && obj.getColumn() == p.getPosition()) {
                obj.interact(p);
                objects.remove(i);
                updateGrid();
            }
        }
    }

    private void updateGrid() {
        for (char[] row : grid) {
            Arrays.fill(row, ' ');
        }
        for (MountainObject obj : objects) {
            grid[obj.getRow()][obj.getColumn()] = obj.getSymbol();
        }
    }

    public void addDistance(int meters) {
        if (meters > 0) {
            distanceTravelled = Math.min(SLOPE_LENGTH, distanceTravelled + meters);
        }
    }

    public char[][] getGrid() {
        char[][] gridCopy = new char[ROWS][COLUMNS];
        for (int row = 0; row < ROWS; row++) {
            System.arraycopy(grid[row], 0, gridCopy[row], 0 , COLUMNS);
        }
        return gridCopy;
    }

    public List<MountainObject> getObjects() {
        return List.copyOf(objects);
    }

    public int getDistanceTravelled() {
        return distanceTravelled;
    }

    public boolean isFinished() {
        return distanceTravelled >= SLOPE_LENGTH;
    }
}
