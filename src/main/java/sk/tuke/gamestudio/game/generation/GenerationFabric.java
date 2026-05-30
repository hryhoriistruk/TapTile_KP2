package sk.tuke.gamestudio.game.generation;

import sk.tuke.gamestudio.game.Field;
import sk.tuke.gamestudio.game.exceptions.LevelNotGeneratedException;
import sk.tuke.gamestudio.game.generation.strategies.Strategy;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class GenerationFabric {
    public Field generateField(Strategy strategy) throws LevelNotGeneratedException {
        String filename = strategy.getLevelFileName();

        List<char[]> levelData = new ArrayList<>();

        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filename);

        if (inputStream == null) {
            throw new LevelNotGeneratedException("Level file not found: " + filename);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                levelData.add(line.replace(" ", "").toCharArray());
            }
        } catch (Exception e) {
            throw new LevelNotGeneratedException("Error of reading of file: " + filename);
        }

        char[][] levelArray = levelData.toArray(new char[0][]);

        return new Field(levelArray.length, levelArray[0].length,
                strategy.getScore());
    }
}
