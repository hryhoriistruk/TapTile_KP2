import org.junit.Assert;
import org.junit.Test;
import org.taptile.core.entity.Comment;
import org.taptile.core.services.CommentService;
import org.taptile.core.services.CommentServiceJDBC;

import java.util.Date;
import java.util.List;

public class CommentServiceTest {
    private final CommentService commentService;

    public CommentServiceTest() {
        commentService = new CommentServiceJDBC();
    }

    @Test
    public void addAndGetCommentsTest() {
        commentService.addComment(new Comment("Jaro", "org/sudoku",
                "Hi", new Date()));

        commentService.addComment(new Comment("Jaro", "org/sudoku",
                "Hi", new Date()));

        List<Comment> comments = commentService.getComments("org/sudoku");

        Assert.assertEquals(2, comments.size());
    }

    @Test
    public void resetTest() {
        commentService.reset();

        List<Comment> comments = commentService.getComments("org/sudoku");

        Assert.assertEquals(0, comments.size());
    }
}
