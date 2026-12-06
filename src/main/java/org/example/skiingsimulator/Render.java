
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

        for (int row = 0; row < grid.length; row++) {
            System.out.print("+-----+-----+-----+-----+-----+");
            System.out.println();
            System.out.print("|");

            for (int column = 0; column < grid[row].length; column++) {
                char cell = grid[row][column];
                String symbol;
                if (row == PLAYER_ROW && column == p.getPosition()) {
                    symbol = "⛷️";
                } else {
                    switch (cell) {
                        case 'T':
                            symbol = "🎄";
                            break;
                        case 'R':
                            symbol = "🪨";
                            break;
                        case '*':
                            symbol = "💫";
                            break;
                        default:
                            symbol = " ";
                            break;
                    }
                }

                if (symbol.length() > 1) {
                    System.out.print("  " + symbol + " |");
                } else {
                    System.out.print("   " + symbol + " |");
                }
            }
            System.out.println();
        }

        System.out.println("+-----+-----+-----+-----+-----+");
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
        System.out.println("Distance: " + mount.getDistanceTravelled() + " / " + Mountain.SLOPE_LENGTH + " m");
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
