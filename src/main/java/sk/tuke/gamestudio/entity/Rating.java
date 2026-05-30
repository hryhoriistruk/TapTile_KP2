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
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(AccessLevel.NONE)
    private Long id;

    @NonNull
    private String game;

    @NonNull
    private String player;

    @NonNull
    private Integer rating;

    @NonNull
    private Date ratedOn;

    public Rating(String game, String player, Integer rating, Date ratedOn) {
        this.game = game;
        this.player = player;
        this.rating = rating;
        this.ratedOn = ratedOn;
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

    public Integer getRating() {
        return rating;
    }

    public Date getRatedOn() {
        return ratedOn;
    }
}
