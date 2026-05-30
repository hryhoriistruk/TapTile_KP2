package sk.tuke.gamestudio.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import sk.tuke.gamestudio.dto.request.RatingRequest;
import sk.tuke.gamestudio.dto.response.AverageRatingResponse;
import sk.tuke.gamestudio.dto.response.RatingResponse;
import sk.tuke.gamestudio.service.RatingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/ratings/")
@RequiredArgsConstructor
public class RatingController {
    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<RatingResponse> saveRating(@Valid @RequestBody RatingRequest ratingRequest) {
        RatingResponse ratingResponse = ratingService.saveRating(ratingRequest);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(ratingResponse.id())
                .toUri();

        return ResponseEntity.created(location).body(ratingResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<RatingResponse> findRatingById(@PathVariable long id) throws EntityNotFoundException {
        RatingResponse ratingResponse = ratingService.findRatingById(id);

        return ResponseEntity.ok(ratingResponse);
    }

    @GetMapping("/player")
    public ResponseEntity<RatingResponse> findRatingsByGameAndPlayer(@RequestParam String game,
                                                                     @RequestParam String player) {
        return ResponseEntity.ok(ratingService.findRatingByGameAndPlayer(game, player));
    }

    @GetMapping("/avg/{game}")
    public ResponseEntity<AverageRatingResponse> findAverageRatingsByGame(@PathVariable String game) {
        Double averageRating = ratingService.getAverageRatingByGame(game);
        return ResponseEntity.ok(new AverageRatingResponse(averageRating));
    }

    @GetMapping
    public ResponseEntity<List<RatingResponse>> findAllRatings() {
        return ResponseEntity.ok(ratingService.findAllRatings());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteRatingById(@PathVariable long id) throws EntityNotFoundException {
        ratingService.deleteRatingById(id);

        return ResponseEntity.noContent().build();
    }
}
