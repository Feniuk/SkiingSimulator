package org.example.skiingsimulator;

import java.io.IOException;

public class Game {
    private final Player player;
    private final Mountain mountain;
    private final Difficulty difficulty;
    private final Render rend;
    private static final int METRES_PER_ROW = 25;
    private static final long NANOS_PER_SECOND = 1_000_000_000L;
    private static final int PLAYER_ROW = 8;
    private static final int SLOPE_LENGTH = 2000;
    private double distanceTraveled;

    public Game(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.player = new Player();
        this.mountain = new Mountain(difficulty);
        this.rend = new Render();
        this.distanceTraveled = 0;
    }

    public void start() throws IOException {
        String result = "";
        try (KeyboardEnter keyboard = new KeyboardEnter()) {
            boolean running = true;
            long lastUpdatedTime = System.nanoTime();

            while (running) {
                long curremtTime = System.nanoTime();
                double seconds = (curremtTime - lastUpdatedTime) / (double) NANOS_PER_SECOND;

                lastUpdatedTime = curremtTime;

                updateMountain(seconds);
                rend.render(mountain, player, difficulty);

                int key = keyboard.readKey();
                if (key != -1) {
                    char input = Character.toLowerCase((char) key);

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
                }
                if (!running) {
                    break;
                }

                mountain.collisionHandle(player, PLAYER_ROW);

                if (player.getHealth() <= 0) {
                    result = "You deied!";
                    running = false;
                } else if (mountain.isFinished()) {
                    result = "Finish! GAME OVER!";
                    running = false;
                }
            }
        }
        rend.showResults(result, player, mountain);
    }

    private void updateMountain (double seconds) {
        double speedMs = difficulty.getSpeed() / 3.6;
        double prevDist = distanceTraveled;
        distanceTraveled = Math.min(SLOPE_LENGTH, distanceTraveled + speedMs * seconds);

        int previousRows = (int) (prevDist / METRES_PER_ROW);
        int currentRows = (int) (prevDist / METRES_PER_ROW);

        for (int i = previousRows; i < currentRows; i++) {
            mountain.scroll();
        }

        int totalDistance = (int) distanceTraveled;
        int additionalDistance = totalDistance - mountain.getDistanceTravelled();
        mountain.addDistance(additionalDistance);
    }
}

