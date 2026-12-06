
package org.example.skiingsimulator;

import java.io.IOException;

public class Game {
    private final Player player;
    private final Mountain mountain;
    private final Difficulty difficulty;
    private final Render rend;

    private static final int METRES_PER_ROW = 10;
    private static final long NANOS_PER_SECOND = 1_000_000_000L;
    private static final int PLAYER_ROW = 8;

    private double distanceTraveled;

    public Game(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.player = new Player();
        this.mountain = new Mountain(difficulty);
        this.rend = new Render();
        this.distanceTraveled = 0;
    }

    public void start() throws IOException, InterruptedException {
        String result = "";
        try (KeyboardEnter keyboard = new KeyboardEnter()) {
            countDown();
            boolean running = true;
            long lastUpdatedTime = System.nanoTime();

            rend.render(mountain, player, difficulty);

            while (running) {
                int key = keyboard.readKey();
                boolean playerMoved = false;

                if (key != -1) {
                    char input = Character.toLowerCase((char) key);
                    int previousPosition = player.getPosition();
                    switch (input) {
                        case 'a':
                            player.moveLeft();
                            break;
                        case 'd':
                            player.moveRight();
                            break;
                        case 'q':
                            result = "You left the game";
                            running = false;
                            break;
                    }

                    playerMoved = previousPosition != player.getPosition();
                }

                if (!running) {
                    break;
                }

                // Check collision after player movement
                mountain.collisionHandle(player, PLAYER_ROW);

                if (player.getHealth() <= 0) {
                    result = "You died!";
                    break;
                }

                long currentTime = System.nanoTime();
                double seconds = (currentTime - lastUpdatedTime) / (double) NANOS_PER_SECOND;

                lastUpdatedTime = currentTime;
                boolean mountainMoved = updateMountain(seconds);

                if (player.getHealth() <= 0) {
                    result = "You died!";
                    break;
                }
                if (mountain.isFinished()) {
                    result = "Finish! GAME OVER!";
                    break;
                }

                if (playerMoved || mountainMoved) {
                    rend.render(mountain, player, difficulty);
                }
            }
        }

        rend.showResults(result, player, mountain);
    }

    private boolean updateMountain(double seconds) {
        double speedMs = difficulty.getSpeed() / 3.6;
        double previousDistance = distanceTraveled;
        distanceTraveled = Math.min(Mountain.SLOPE_LENGTH, distanceTraveled + speedMs * seconds);

        int previousRows = (int) (previousDistance / METRES_PER_ROW);
        int currentRows = (int) (distanceTraveled / METRES_PER_ROW);

        // Scroll one row at a time.
        for (int i = previousRows; i < currentRows; i++) {
            mountain.scroll();
            mountain.collisionHandle(player, PLAYER_ROW);
            if (player.getHealth() <= 0) {
                break;
            }
        }
        int totalDistance = (int) distanceTraveled;
        int additionalDistance = totalDistance - mountain.getDistanceTravelled();
        mountain.addDistance(additionalDistance);
        return currentRows > previousRows;
    }

    public void countDown() throws InterruptedException {
        for (int i = 1; i < 4; i++) {
            rend.clearScreen();
            System.out.println();
            System.out.println("          GET READY!");
            System.out.println();
            System.out.println("              " + i + "...");

            Thread.sleep(1000);
        }
        rend.clearScreen();
        System.out.println("==================================");
        System.out.println("          SKIING SIMULATOR");
        System.out.println("==================================");
        System.out.println();
        System.out.println("             START!");
        Thread.sleep(500);
    }
}
