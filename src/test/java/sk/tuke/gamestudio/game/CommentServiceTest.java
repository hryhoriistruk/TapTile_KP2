import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.CommentServiceJDBCImpl;

import java.util.Date;
import java.util.List;

public class CommentServiceTest {
    private final CommentService commentService;

    public CommentServiceTest() {
        commentService = new CommentServiceJDBCImpl();
    }

    @Test
    public void addAndGetCommentsTest() {
        commentService.addComment(new Comment("Jaro", "org/sudoku",
                "Hi", new Date()));

        commentService.addComment(new Comment("Jaro", "org/sudoku",
                "Hi", new Date()));

        List<Comment> comments = commentService.getComments("org/sudoku");

        Assertions.assertEquals(2, comments.size());
    }

    @Test
    public void resetTest() {
        commentService.reset();

        List<Comment> comments = commentService.getComments("org/sudoku");

        Assertions.assertEquals(0, comments.size());
    }
}
