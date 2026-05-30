package sk.tuke.gamestudio.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(AccessLevel.NONE)
    private Long id;

    @NonNull
    private String game;

    @NonNull
    private String player;

    @NonNull
    private String comment;

    @NonNull
    private Date datedOn;

    public Comment(String game, String player, String comment, Date datedOn) {
        this.game = game;
        this.player = player;
        this.comment = comment;
        this.datedOn = datedOn;
    }

    public Long getId() {
        return id;
    }

    public String getGame() {
        return game;
    }

    public String getPlayer() {
        return player;
    }

    public String getComment() {
        return comment;
    }

    public Date getDatedOn() {
        return datedOn;
    }
}
