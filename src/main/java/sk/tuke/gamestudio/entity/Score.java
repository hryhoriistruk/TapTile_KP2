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
public class Score {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NonNull
    private String game;

    @NonNull
    private String player;

    @NonNull
    private Integer points;

    @NonNull
    private Date playedOn;

    public Score(String game, String player, Integer points, Date playedOn) {
        this.game = game;
        this.player = player;
        this.points = points;
        this.playedOn = playedOn;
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

    public Integer getPoints() {
        return points;
    }

    public Date getPlayedOn() {
        return playedOn;
    }
}
