package org.example.skiingsimulator;

public class Bonus extends MountainObject{
    public final int extra;

    public Bonus(int row, int column, int score) {
        super(row, column);
        this.extra = score;
    }

    @Override
    public char getSymbol() {
        return '*';
    }

    @Override
    public void interact(Player player) {
        player.collectBonus(extra);
    }
}
