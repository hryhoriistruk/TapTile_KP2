package sk.tuke.gamestudio.game.generation.strategies;

import java.util.Random;

public abstract class Strategy {
    private int minScore;
    private int maxScore;
    private int minLevel;
    private int maxLevel;
    private final Random random = new Random();

    public Strategy(int minScore, int maxScore, int minLevel, int maxLevel) {
        this.minScore = minScore;

        this.maxScore = maxScore;

        this.minLevel = minLevel;

        this.maxLevel = maxLevel;
    }

    public int getScore() {
        return random.nextInt(minScore, maxScore + 1);
    }

    public String getLevelFileName() {
        int levelNum = minLevel != maxLevel ?
                random.nextInt(minLevel, maxLevel + 1) : minLevel;

        return String.format("level%d_%d.txt", levelNum, random.nextInt(1, 5));
    }

    public int[] getFieldDimensions() {
        return new int[]{8, 8};
    }

    public int getInitialScore() {
        return getScore();
    }
}
