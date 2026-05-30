package sk.tuke.gamestudio.game;

import lombok.Getter;
import lombok.Setter;
import sk.tuke.gamestudio.game.utils.GenerationUtil;

import java.util.stream.IntStream;

@Setter
@Getter
public class Field {
    private final int rowCount;
    private final int columnCount;
    private final Tile[][] tiles;
    private final GenerationUtil generationUtil = new GenerationUtil();
    private int score;

    public int getRowCount() {
        return rowCount;
    }

    public int getColumnCount() {
        return columnCount;
    }

    public int getScore() {
        return score;
    }

    public Field(int rowCount, int columnCount, int score) {
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.score = score;
        tiles = new Tile[rowCount][columnCount];

        fillField(generationUtil.generateField(rowCount, columnCount));
    }

    private void fillField(char[][] levelTiles) {
        IntStream.range(0, rowCount).forEach(
                i -> IntStream.range(0, columnCount).forEach(
                            j -> {
                                if (levelTiles[i][j] != '.') {
                                    tiles[i][j] = new Tile(levelTiles[i][j], i, j);
                                }
                            }
                    )
        );
    }

    public Tile getTile(int row, int col) {
        return (row >= 0 && row < rowCount && col >= 0 && col < columnCount) ? tiles[row][col] : null;
    }

    public boolean isMatch(Tile tile1, Tile tile2) {
        if (tile1 != null && tile2 != null && tile1.getSymbol() == tile2.getSymbol() && tile1 != tile2
                && findPath(tile1, tile2)) {

            tile1.setState(TileState.MATCHED);

            tile2.setState(TileState.MATCHED);

            tiles[tile1.getRow()][tile1.getCol()] = null;

            tiles[tile2.getRow()][tile2.getCol()] = null;

            return true;
        }
        return false;
    }

    public boolean findPath(Tile tile1, Tile tile2) {
        if (tile1 == null || tile2 == null || tile1 == tile2) return false;

        int row1 = tile1.getRow(), col1 = tile1.getCol();
        int row2 = tile2.getRow(), col2 = tile2.getCol();

        if (row1 == row2 && isPathClearRow(row1, col1, col2)) return true;
        if (col1 == col2 && isPathClearColumn(col1, row1, row2)) return true;
        if (findPathWithOneCorner(row1, col1, row2, col2)) return true;
        if (findPathWithTwoCorners(row1, col1, row2, col2)) return true;
        return canConnectThroughOuterEdge(row1, col1, row2, col2);
    }

    private boolean isPathClearRow(int row, int col1, int col2) {
        for (int col = Math.min(col1, col2) + 1; col < Math.max(col1, col2); col++) {
            if (tiles[row][col] != null) return false;
        }
        return true;
    }

    private boolean isPathClearColumn(int col, int row1, int row2) {
        for (int row = Math.min(row1, row2) + 1; row < Math.max(row1, row2); row++) {
            if (tiles[row][col] != null) return false;
        }
        return true;
    }

    private boolean isCellEmpty(int row, int col) {
        return row >= 0 && row < rowCount && col >= 0 && col < columnCount && tiles[row][col] == null;
    }

    private boolean findPathWithOneCorner(int row1, int col1, int row2, int col2) {
        if (isCellEmpty(row1, col2) && isPathClearRow(row1, col1, col2) && isPathClearColumn(col2, row1, row2)) {
            return true;
        }
        if (isCellEmpty(row2, col1) && isPathClearColumn(col1, row1, row2) && isPathClearRow(row2, col1, col2)) {
            return true;
        }
        return false;
    }

    private boolean findPathWithTwoCorners(int row1, int col1, int row2, int col2) {
        for (int row = 0; row < rowCount; row++) {
            if (isCellEmpty(row, col1) && isCellEmpty(row, col2) &&
                    isPathClearColumn(col1, row1, row) &&
                    isPathClearRow(row, col1, col2) &&
                    isPathClearColumn(col2, row, row2)) {
                return true;
            }
        }

        for (int col = 0; col < columnCount; col++) {
            if (isCellEmpty(row1, col) && isCellEmpty(row2, col) &&
                    isPathClearRow(row1, col1, col) &&
                    isPathClearColumn(col, row1, row2) &&
                    isPathClearRow(row2, col, col2)) {
                return true;
            }
        }
        return false;
    }

    private boolean canConnectThroughOuterEdge(int row1, int col1, int row2, int col2) {
        if (row1 == 0 && row2 == 0) {
            return true;
        }

        if (row1 == rowCount - 1 && row2 == rowCount - 1) {
            return true;
        }

        if (col1 == 0 && col2 == 0) {
            return true;
        }

        return (col1 == columnCount - 1 && col2 == columnCount - 1);
    }
}
