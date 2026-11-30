package org.example.skiingsimulator;

public abstract class MountainObject {
    private int row;
    private int column;

    public MountainObject(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn () {
        return column;
    }

    public void moveDownHill () {
        row++;
    }

    public abstract char getSymbol();
    public abstract void interact(Player player);
}
