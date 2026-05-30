package sk.tuke.gamestudio.game.exceptions;

public class FieldSizeException extends RuntimeException {
    private final int fieldSize;

    public FieldSizeException(String message, int fieldSize) {
        super(message);

        this.fieldSize = fieldSize;
    }

    public FieldSizeException(Throwable cause, int fieldSize) {
        super(cause);

        this.fieldSize = fieldSize;
    }

    public int getFieldSize() {
        return fieldSize;
    }
}
