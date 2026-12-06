package org.example.skiingsimulator;

public class Render {
    private static final int PLAYER_ROW = 8;

    public void render(Mountain mount, Player p, Difficulty difficulty) {
        clearScreen();

        System.out.println("==================================");
        System.out.println("          SKIING SIMULATOR");
        System.out.println("==================================");
        System.out.println("Health: " + p.getHealth());
        System.out.println("Score: " + p.getScore());
        System.out.println("Distance: " + mount.getDistanceTravelled() + " / " + Mountain.SLOPE_LENGTH + " m");
        System.out.println("Speed: " + difficulty.getSpeed() + " km/h");
        System.out.println();
        System.out.println("             MOUNTAIN");

        char[][] grid = mount.getGrid();

        // drawing the mountain
        for (int row = 0; row < grid.length; row++) {
            System.out.print("+---+---+---+---+---+");
            System.out.println();
            for (int column = 0; column < grid[row].length; column++) {
                char symbol = grid[row][column];
                if (row == PLAYER_ROW && column == p.getPosition()) {
                    symbol = 'S';
                }
                System.out.print("| " + symbol + " ");
            }
            System.out.println("|");
        }
        System.out.println("+---+---+---+---+---+");
        System.out.println();
        System.out.println("Controls: A - Left | D - Right");
    }

    public void showResults(String result, Player p, Mountain mount) {
        clearScreen();
        System.out.println("==================================");
        System.out.println("           GAME RESULTS");
        System.out.println("==================================");

        System.out.println();

        System.out.println(result);

        System.out.println();
        System.out.println("Final Score: " + p.getScore());
        System.out.println("Distance: " + mount.getDistanceTravelled() + " / 3000 m");
        System.out.println("Remaining Health: " + p.getHealth());

        System.out.println();
        System.out.println("==================================");
        System.out.println("          GAME OVER");
        System.out.println("==================================");
    }

    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
