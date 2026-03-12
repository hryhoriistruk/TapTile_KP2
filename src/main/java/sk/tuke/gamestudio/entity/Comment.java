package org.taptile.core.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
public class Comment {
    private String player;

    private String game;

    private String comment;

    private Date datedOn;

    @Override
    public String toString() {
        return player + ":" + comment + "|" + datedOn;
    }
}


