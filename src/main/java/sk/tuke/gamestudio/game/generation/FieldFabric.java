package sk.tuke.gamestudio.game.generation;

import sk.tuke.gamestudio.game.Field;
import sk.tuke.gamestudio.game.generation.strategies.Strategy;

public class FieldFabric {
    public Field getField(Strategy strategy) {
        int[] dimensions = strategy.getFieldDimensions();
        int score = strategy.getInitialScore();
        return new Field(dimensions[0], dimensions[1], score);
    }
}
