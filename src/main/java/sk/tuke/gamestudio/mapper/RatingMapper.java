package sk.tuke.gamestudio.mapper;

import sk.tuke.gamestudio.dto.request.RatingRequest;
import sk.tuke.gamestudio.dto.response.RatingResponse;
import sk.tuke.gamestudio.entity.Rating;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RatingMapper {
    Rating fromRequest(RatingRequest ratingRequest);

    RatingResponse toResponse(Rating rating);
}
