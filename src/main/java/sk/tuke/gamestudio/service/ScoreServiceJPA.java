package sk.tuke.gamestudio.service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.tuke.gamestudio.dto.request.ScoreRequest;
import sk.tuke.gamestudio.dto.response.ScoreResponse;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.repository.ScoreJpaRepository;

import java.util.Date;
import java.util.List;

@Service
@Primary
@RequiredArgsConstructor
public class ScoreServiceJPA implements ScoreService {
    private final ScoreJpaRepository scoreJpaRepository;

    @Override
    @Transactional
    public void addScore(Score score) {
        scoreJpaRepository.save(score);
    }

    @Override
    public List<Score> getTopScores(String game) {
        return scoreJpaRepository.findTop10ByGameOrderByPointsDesc(game);
    }

    @Override
    @Transactional
    public void reset() {
        scoreJpaRepository.deleteAll();
    }

    @Override
    @Transactional
    public ScoreResponse createScore(ScoreRequest request) {
        Score score = new Score(request.game(), request.player(), request.points(), new Date());
        Score savedScore = scoreJpaRepository.save(score);
        return new ScoreResponse(savedScore.getId(), savedScore.getGame(), savedScore.getPlayer(), savedScore.getPoints(), savedScore.getPlayedOn());
    }

    @Override
    public ScoreResponse findScoreById(long id) {
        Score score = scoreJpaRepository.findById(id).orElse(null);
        if (score == null) return null;
        return new ScoreResponse(score.getId(), score.getGame(), score.getPlayer(), score.getPoints(), score.getPlayedOn());
    }

    @Override
    public List<ScoreResponse> findTopByGame(String game) {
        List<Score> scores = scoreJpaRepository.findTop10ByGameOrderByPointsDesc(game);
        return scores.stream()
                .map(s -> new ScoreResponse(s.getId(), s.getGame(), s.getPlayer(), s.getPoints(), s.getPlayedOn()))
                .toList();
    }

    @Override
    public List<ScoreResponse> findAll() {
        List<Score> scores = scoreJpaRepository.findAll();
        return scores.stream()
                .map(s -> new ScoreResponse(s.getId(), s.getGame(), s.getPlayer(), s.getPoints(), s.getPlayedOn()))
                .toList();
    }

    @Override
    @Transactional
    public ScoreResponse updateScore(long id, ScoreRequest request) {
        Score score = scoreJpaRepository.findById(id).orElse(null);
        if (score == null) return null;
        score.setGame(request.game());
        score.setPlayer(request.player());
        score.setPoints(request.points());
        Score savedScore = scoreJpaRepository.save(score);
        return new ScoreResponse(savedScore.getId(), savedScore.getGame(), savedScore.getPlayer(), savedScore.getPoints(), savedScore.getPlayedOn());
    }

    @Override
    @Transactional
    public void deleteScoreById(long id) {
        scoreJpaRepository.deleteById(id);
    }
}
