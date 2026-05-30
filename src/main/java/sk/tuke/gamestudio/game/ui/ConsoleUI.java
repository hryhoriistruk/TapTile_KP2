package sk.tuke.gamestudio.game.ui;

import sk.tuke.gamestudio.game.Field;
import sk.tuke.gamestudio.game.Level;
import sk.tuke.gamestudio.game.Tile;
import sk.tuke.gamestudio.game.TileState;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.game.generation.strategies.EasyStrategy;
import sk.tuke.gamestudio.game.generation.strategies.HardStrategy;
import sk.tuke.gamestudio.game.generation.strategies.MiddleStrategy;
import sk.tuke.gamestudio.game.generation.strategies.Strategy;
import sk.tuke.gamestudio.service.*;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConsoleUI {
    private static final String GAME_NAME = "TAPTILE";
    private static final String DIFFICULTY_SETTING_MESSAGE = """ 
                                                              Виберіть рівень складності:
                                                              Easy
                                                              Middle
                                                              Hard
            
                                                              x - Вийти з гри""";

    private final Scanner scanner = new Scanner(System.in);
    private Field field;
    private final CommentService commentService = new CommentServiceJDBCImpl();
    private final RatingService ratingService = new RatingServiceJDBCImpl();
    private final ScoreService scoreService = new ScoreServiceJDBCImpl();
    private final Random random = new Random();

    public void playGame() {
        try {
            Set<Integer> completedLevels = new HashSet<>();

            showGameIntro();

            startGame(completedLevels);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }

    public void startGame(Set<Integer> completedLevels) {
        if (completedLevels.size() == 5) {
            System.out.println("🎉 Game over, you win! 🎉");
            return;
        }

        String selectedDifficulty = chooseDifficulty(completedLevels);

        if (selectedDifficulty.equalsIgnoreCase("x")) {
            System.out.println("Tnx! 🎉");
            return;
        }

        int levelNo = completedLevels.size() + 1;

        Level level = new Level(levelNo, selectedDifficulty, getStrategy(levelNo));

        ConsoleUI ui = new ConsoleUI();

        ui.play(level);

        completedLevels.add(levelNo);

        startGame(completedLevels);
    }

    public String chooseDifficulty(Set<Integer> completedLevels) {
        String selectedDifficulty = getAnswer(DIFFICULTY_SETTING_MESSAGE);

        Set<String> validAnswers = Set.of("easy", "middle", "hard");

        if (selectedDifficulty.equalsIgnoreCase("x")
                || validAnswers.contains(selectedDifficulty.toLowerCase())) {
            return selectedDifficulty;
        }

        System.out.println("❌ Ви вже проходили цей рівень або він не існує! Виберіть інший.");

        return chooseDifficulty(completedLevels);
    }

    public void showGameIntro() {
        System.out.println("=====================================");
        System.out.println("       🎮 Ласкаво просимо у 3 ЛІНІЇ! 🎮");
        System.out.println("  Ваше завдання: з'єднувати пари плиток,");
        System.out.println("  використовуючи не більше 3 ліній.");
        System.out.println("=====================================");
        System.out.println();
    }

    public void play(Level level) {
        String name = getAnswer("Enter player name: ");

        System.out.println("🎯 Початок рівня " + level.getLevelNumber()
                + " (" + level.getDifficulty() + ")");

        this.field = level.getField();

        while (field != null) {
            show();
            if (level.isLevelCompleted()) {
                System.out.println("🎉 Рівень " + level.getLevelNumber() + " пройдено!");
                break;
            }
            handleInput();
        }

        saveUserActivity(name);

        printUsersActivities();

        System.out.println("Thanks you for playing my game!");
    }

    private Strategy getStrategy(int levelNo) {
        if (levelNo < 3)
            return new EasyStrategy();

        else if (levelNo < 5)
            return new MiddleStrategy();

        return new HardStrategy();
    }

    private String getAnswer(String message) {
        System.out.print(message);

        return scanner.nextLine();
    }

    private void saveUserActivity(String playerName) {
        commentService.addComment(new Comment(playerName, GAME_NAME, getAnswer("Enter comment: "), new Date()));

        ratingService.setRating(new Rating(GAME_NAME, playerName, field.getScore(), new Date()));

        scoreService.addScore(new Score(playerName, GAME_NAME, field.getScore(), new Date()));
    }

    private void printUsersActivities() {
        commentService.getComments(GAME_NAME).forEach(System.out::println);

        System.out.println("***AVERAGE RATING***");

        System.out.println("***" + ratingService.getAverageRating(GAME_NAME) + "***");

        System.out.println("***TOP SCORES***");

        scoreService.getTopScores(GAME_NAME).forEach(System.out::println);
    }

    private void show() {
        System.out.print("    ");
        for (int col = 0; col < field.getColumnCount(); col++) {
            System.out.printf("%3d", col);
        }
        System.out.println();

        for (int row = 0; row < field.getRowCount(); row++) {
            System.out.printf("%3d ", row);
            for (int col = 0; col < field.getColumnCount(); col++) {
                Tile tile = field.getTile(row, col);
                System.out.printf("%3s", (tile != null && tile.getState() != TileState.MATCHED) ?
                        tile.getSymbol() : ".");
            }
            System.out.println();
        }
    }

    private void handleInput() {
        System.out.print("Введіть координати двох плиток (row1 col1 row2 col2) або -1 для виходу: ");
        String input = scanner.nextLine().trim();

        if (input.equals("-1")) {
            System.out.println("🚪 Вихід з гри...");
            System.exit(0);
        }

        Pattern pattern = Pattern.compile("^(\\d+) (\\d+) (\\d+) (\\d+)$");

        Matcher matcher = pattern.matcher(input);

        if (matcher.matches()) {
            int row1 = Integer.parseInt(matcher.group(1));
            int col1 = Integer.parseInt(matcher.group(2));
            int row2 = Integer.parseInt(matcher.group(3));
            int col2 = Integer.parseInt(matcher.group(4));

            if (isValidMove(row1, col1, row2, col2)) {
                Tile tile1 = field.getTile(row1, col1);
                Tile tile2 = field.getTile(row2, col2);

                if (tile1 != null && tile2 != null && field.isMatch(tile1, tile2)) {
                    field.isMatch(tile1, tile2);
                    System.out.println("✅ Плитки з'єднані!");
                } else {
                    System.out.println("❌ Неможливо з'єднати!");
                }
            } else {
                System.out.println("❌ Некоректні координати! Спробуйте ще раз.");
            }
        } else {
            System.out.println("❌ Неправильний формат! Введіть 4 числа, розділених пробілом (наприклад: 0 1 0 3).");
        }
    }

    private boolean isValidMove(int row1, int col1, int row2, int col2) {
        return row1 >= 0 && row1 < field.getRowCount() &&
                col1 >= 0 && col1 < field.getColumnCount() &&
                row2 >= 0 && row2 < field.getRowCount() &&
                col2 >= 0 && col2 < field.getColumnCount();
    }
}
