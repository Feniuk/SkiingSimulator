package org.example.skiingsimulator;

import java.io.IOException;

public class Game {
    private final Player player;
    private final Mountain mountain;
    private final Difficulty difficulty;
    private final Render rend;

    public Game(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.player = new Player();
        this.mountain = new Mountain(difficulty);
        this.rend = new Render();
    }

    public void start() throws IOException {
        try (KeyboardEnter keyboard = new KeyboardEnter()) {
            ;
            boolean running = true;
            while (running) {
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
                            running = false;
                            break;
                    }
                }
            }
        }
    }
}

