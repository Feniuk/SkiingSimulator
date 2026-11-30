package org.example.skiingsimulator;

public enum Difficulty {
    EASY(20, "Low", 30),
    MEDIUM(40, "Medium", 35),
    HARD(60, "High", 45);

    private final int speedKmh;
    private final String obstacleFrequency;
    private final int starBonusPoints;

    Difficulty(int speedKmh, String obstacleFrequency, int starBonusPoints) {
        this.speedKmh = speedKmh;
        this.obstacleFrequency = obstacleFrequency;
        this.starBonusPoints = starBonusPoints;
    }

    public int getSpeedKmh() {
        return speedKmh;
    }

    public String getObstacleFrequency() {
        return obstacleFrequency;
    }

    public int getStarBonusPoints() {
        return starBonusPoints;
    }
}

