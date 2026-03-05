package org.taptile.core.services;

import org.taptile.core.entity.Rating;
import org.taptile.core.exceptions.RatingException;

public interface RatingService {
    void setRating(Rating rating) throws RatingException;
    int getAverageRating(String game) throws RatingException;
    int getRating(String game, String player) throws RatingException;
    void reset() throws RatingException;
}
