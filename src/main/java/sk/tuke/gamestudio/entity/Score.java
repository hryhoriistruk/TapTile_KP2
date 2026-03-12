package org.taptile.core.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
public class Score {
    private String player;

    private String game;

    private int points;

    private Date playedOn;

    @Override
    public String toString() {
        return "player:" + player + "|" + points + "|" + playedOn;
    }
}
