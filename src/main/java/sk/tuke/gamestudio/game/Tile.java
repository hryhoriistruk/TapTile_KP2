package sk.tuke.gamestudio.game;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Tile {
    private TileState state;
    private char symbol;
    private int row;
    private int col;

    public Tile(char symbol, int row, int col) {
        this.symbol = symbol;
        this.row = row;
        this.col = col;
        this.state = TileState.VISIBLE;
    }

    public TileState getState() {
        return state;
    }

    public void setState(TileState state) {
        this.state = state;
    }

    public char getSymbol() {
        return symbol;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String toString() {
        return state == TileState.MATCHED ? "." : String.valueOf(symbol);
    }
}
