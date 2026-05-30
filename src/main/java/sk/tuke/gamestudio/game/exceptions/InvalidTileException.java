package sk.tuke.gamestudio.game.exceptions;

public class InvalidTileException extends RuntimeException {
    public InvalidTileException(String message) {
        super(message);
    }

    public InvalidTileException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidTileException(Throwable cause) {
        super(cause);
    }
}
