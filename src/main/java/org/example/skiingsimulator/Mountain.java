
package org.example.skiingsimulator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Mountain {
    private static final int ROWS = 10;
    private static final int COLUMNS = 5;
    public static final int SLOPE_LENGTH = 250;
    private static final int STAR_CHANCE = 5;

    private final char[][] grid;
    private final ArrayList<MountainObject> objects;
    private final Random random;
    private final Difficulty difficulty;

    private int distanceTravelled;

    // Last column of the guaranteed safe path.
    private int safePathColumn;

    public Mountain(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.grid = new char[ROWS][COLUMNS];
        this.objects = new ArrayList<>();
        this.random = new Random();
        this.distanceTravelled = 0;
        this.safePathColumn = 2;

        for (int row = 0; row < ROWS; row++) {
            generateRandomRow(row);
        }
        generateInitialSafePath();
        updateGrid();
    }

    private void generateRandomRow(int row) {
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

    private void generateInitialSafePath() {
        safePathColumn = 2;

        for (int row = ROWS - 3; row >= 0; row--) {
            safePathColumn = getNextSafeColumn(safePathColumn);
            // Make sure this cell contains no dangerous obstacle.
            removeObstacle(row, safePathColumn);
        }
    }

    private int getNextSafeColumn(int previousColumn) {
        int minColumn = Math.max(0, previousColumn - 1);
        int maxColumn = Math.min(COLUMNS - 1, previousColumn + 1);
        return random.nextInt(maxColumn - minColumn + 1) + minColumn;
    }

    private void removeObstacle(int row, int column) {
        for (int i = objects.size() - 1; i >= 0; i--) {
            MountainObject obj = objects.get(i);

            if (obj.getRow() == row && obj.getColumn() == column) {
                if (obj instanceof Tree || obj instanceof Rock) {
                    objects.remove(i);
                }
            }
        }
    }

    private void generateNextSafeRow() {
        generateRandomRow(0);
        // Extend the existing safe path into the new row.
        safePathColumn = getNextSafeColumn(safePathColumn);
        // Remove a dangerous obstacle if it blocks the safe route.
        removeObstacle(0, safePathColumn);
    }

    public void scroll() {
        for (MountainObject obj : objects) {
            obj.moveDownHill();
        }
        for (int i = objects.size() - 1; i >= 0; i--) {
            MountainObject obj = objects.get(i);
            if (obj.getRow() >= ROWS) {
                objects.remove(i);
            }
        }
        generateNextSafeRow();
        updateGrid();
    }

    public void collisionHandle(Player p, int playerRow) {
        for (int i = objects.size() - 1; i >= 0; i--) {
            MountainObject obj = objects.get(i);
            if (obj.getRow() == playerRow &&
                    obj.getColumn() == p.getPosition()) {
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
            distanceTravelled = Math.min(
                    SLOPE_LENGTH,
                    distanceTravelled + meters
            );
        }
    }

    public char[][] getGrid() {
        char[][] gridCopy = new char[ROWS][COLUMNS];
        for (int row = 0; row < ROWS; row++) {
            System.arraycopy(grid[row], 0, gridCopy[row], 0, COLUMNS);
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
