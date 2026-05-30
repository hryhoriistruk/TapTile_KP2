package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.dto.request.ScoreRequest;
import sk.tuke.gamestudio.dto.response.ScoreResponse;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.game.exceptions.ScoreException;

import java.util.List;

public interface ScoreService {
    void addScore(Score score) throws ScoreException;
    List<Score> getTopScores(String game) throws ScoreException;
    void reset() throws ScoreException;
    ScoreResponse createScore(ScoreRequest request);
    ScoreResponse findScoreById(long id);
    List<ScoreResponse> findTopByGame(String game);
    List<ScoreResponse> findAll();
    ScoreResponse updateScore(long id, ScoreRequest request);
    void deleteScoreById(long id);
}
