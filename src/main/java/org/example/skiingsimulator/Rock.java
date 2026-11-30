package org.example.skiingsimulator;

public class Rock extends MountainObject {
    public  static final int DAMAGE = 35;

    public Rock(int row, int column) {
        super(row, column);
    }

    @Override
    public char getSymbol() {
        return 'R';
    }

    @Override
    public void interact(Player player) {
        player.takeDamage(DAMAGE);
    }
}
