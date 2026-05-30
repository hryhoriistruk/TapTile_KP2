package sk.tuke.gamestudio.mapper;

import sk.tuke.gamestudio.dto.request.ScoreRequest;
import sk.tuke.gamestudio.dto.response.ScoreResponse;
import sk.tuke.gamestudio.entity.Score;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScoreMapper {
    Score fromRequest(ScoreRequest request);

    ScoreResponse toResponse(Score score);

    void updateScoreFromRequest(ScoreRequest request,
                                @MappingTarget Score score);
}
