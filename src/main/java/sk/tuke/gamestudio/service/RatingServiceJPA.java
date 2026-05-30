package sk.tuke.gamestudio.service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.tuke.gamestudio.dto.request.RatingRequest;
import sk.tuke.gamestudio.dto.response.RatingResponse;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.repository.RatingJpaRepository;

import java.util.Date;
import java.util.List;

@Service
@Primary
@RequiredArgsConstructor
public class RatingServiceJPA implements RatingService {
    private final RatingJpaRepository ratingJpaRepository;

    @Override
    @Transactional
    public void setRating(Rating rating) {
        Rating existing = ratingJpaRepository.findRatingByGameAndPlayer(rating.getGame(), rating.getPlayer());
        if (existing != null) {
            existing.setRating(rating.getRating());
            existing.setRatedOn(rating.getRatedOn());
            ratingJpaRepository.save(existing);
        } else {
            ratingJpaRepository.save(rating);
        }
    }

    @Override
    public int getRating(String game, String player) {
        Rating rating = ratingJpaRepository.findRatingByGameAndPlayer(game, player);
        return rating != null ? rating.getRating() : -1;
    }

    @Override
    public int getAverageRating(String game) {
        Double avg = ratingJpaRepository.getAverageRatingByGame(game);
        return avg != null ? avg.intValue() : -1;
    }

    @Override
    @Transactional
    public void reset() {
        ratingJpaRepository.deleteAll();
    }

    @Override
    @Transactional
    public RatingResponse createRating(RatingRequest request) {
        Rating rating = new Rating(request.game(), request.player(), request.rating(), new Date());
        Rating savedRating = ratingJpaRepository.save(rating);
        return new RatingResponse(savedRating.getId(), savedRating.getGame(), savedRating.getPlayer(), savedRating.getRating(), savedRating.getRatedOn());
    }

    @Override
    public RatingResponse findRatingById(long id) {
        Rating rating = ratingJpaRepository.findById(id).orElse(null);
        if (rating == null) return null;
        return new RatingResponse(rating.getId(), rating.getGame(), rating.getPlayer(), rating.getRating(), rating.getRatedOn());
    }

    @Override
    public List<RatingResponse> findRatingsByGame(String game) {
        List<Rating> ratings = ratingJpaRepository.findAll();
        return ratings.stream()
                .filter(r -> r.getGame().equals(game))
                .map(r -> new RatingResponse(r.getId(), r.getGame(), r.getPlayer(), r.getRating(), r.getRatedOn()))
                .toList();
    }

    @Override
    public List<RatingResponse> findAll() {
        List<Rating> ratings = ratingJpaRepository.findAll();
        return ratings.stream()
                .map(r -> new RatingResponse(r.getId(), r.getGame(), r.getPlayer(), r.getRating(), r.getRatedOn()))
                .toList();
    }

    @Override
    @Transactional
    public RatingResponse updateRating(long id, RatingRequest request) {
        Rating rating = ratingJpaRepository.findById(id).orElse(null);
        if (rating == null) return null;
        rating.setGame(request.game());
        rating.setPlayer(request.player());
        rating.setRating(request.rating());
        Rating savedRating = ratingJpaRepository.save(rating);
        return new RatingResponse(savedRating.getId(), savedRating.getGame(), savedRating.getPlayer(), savedRating.getRating(), savedRating.getRatedOn());
    }

    @Override
    @Transactional
    public void deleteRatingById(long id) {
        ratingJpaRepository.deleteById(id);
    }

    @Override
    public RatingResponse saveRating(RatingRequest request) {
        return createRating(request);
    }

    @Override
    public RatingResponse findRatingByGameAndPlayer(String game, String player) {
        Rating rating = ratingJpaRepository.findRatingByGameAndPlayer(game, player);
        if (rating == null) return null;
        return new RatingResponse(rating.getId(), rating.getGame(), rating.getPlayer(), rating.getRating(), rating.getRatedOn());
    }

    @Override
    public Double getAverageRatingByGame(String game) {
        return ratingJpaRepository.getAverageRatingByGame(game);
    }

    @Override
    public List<RatingResponse> findAllRatings() {
        return findAll();
    }
}
