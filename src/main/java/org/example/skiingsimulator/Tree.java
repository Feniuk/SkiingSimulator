package org.example.skiingsimulator;

public class Tree extends MountainObject {
    public static final int DAMAGE = 20;

    public Tree(int row, int column) {
        super(row, column);
    }

    @Override
    public char getSymbol() {
        return 'T';
    }

    @Override
    public void interact(Player player) {
        player.takeDamage(DAMAGE);
    }
}
