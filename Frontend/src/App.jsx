import { useCallback, useEffect, useMemo, useRef, useState } from "react";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || "http://localhost:8080/api/v1";
const GAME_NAME = "taptile";
const BOARD_SIZE = 16;
const ROUND_SECONDS = 30;
const COMMENTS_POLL_MS = 5000;

function formatDateNow() {
  return new Date().toISOString();
}

async function apiRequest(path, options = {}) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    headers: { "Content-Type": "application/json", ...(options.headers || {}) },
    ...options
  });

  if (!response.ok) {
    const text = await response.text();
    throw new Error(text || `HTTP ${response.status}`);
  }

  if (response.status === 204) return null;
  return response.json();
}

export default function App() {
  const [introOpen, setIntroOpen] = useState(true);
  const [player, setPlayer] = useState("");

  const [score, setScore] = useState(0);
  const [timeLeft, setTimeLeft] = useState(ROUND_SECONDS);
  const [activeTile, setActiveTile] = useState(-1);
  const [gameRunning, setGameRunning] = useState(false);
  const [gameMessage, setGameMessage] = useState("");

  const [scores, setScores] = useState([]);
  const [avgRating, setAvgRating] = useState("—");
  const [ratingValue, setRatingValue] = useState(5);
  const [commentText, setCommentText] = useState("");
  const [comments, setComments] = useState([]);
  const [commentsLoading, setCommentsLoading] = useState(false);
  const [commentsError, setCommentsError] = useState(null);

  const intervalRef = useRef(null);
  const scoreRef = useRef(0);
  /** One finish + one POST /scores per round (Strict Mode can double-invoke setState updaters). */
  const roundFinishedRef = useRef(false);

  useEffect(() => {
    scoreRef.current = score;
  }, [score]);

  const boardIndices = useMemo(() => Array.from({ length: BOARD_SIZE }, (_, i) => i), []);

  const requirePlayer = useCallback(() => {
    const name = player.trim();
    if (!name) {
      setGameMessage("Enter your name.");
      return null;
    }
    return name;
  }, [player]);

  const pickTile = useCallback(() => {
    setActiveTile(Math.floor(Math.random() * BOARD_SIZE));
  }, []);

  const loadTopScores = useCallback(async () => {
    try {
      const data = await apiRequest(`/scores/top/${GAME_NAME}`);
      setScores(Array.isArray(data) ? data.slice(0, 10) : []);
    } catch {
      setScores([]);
    }
  }, []);

  const loadAverageRating = useCallback(async () => {
    try {
      const data = await apiRequest(`/ratings/avg/${GAME_NAME}`);
      if (data && typeof data.averageRating === "number") {
        setAvgRating(data.averageRating.toFixed(2));
        return;
      }
      setAvgRating("—");
    } catch {
      setAvgRating("—");
    }
  }, []);

  const loadComments = useCallback(async () => {
    setCommentsLoading(true);
    setCommentsError(null);
    try {
      const data = await apiRequest(`/comments/by-game/${GAME_NAME}`);
      const normalized = Array.isArray(data) ? data : [];
      setComments(normalized.slice(-20).reverse());
    } catch (error) {
      setComments([]);
      setCommentsError(error.message);
    } finally {
      setCommentsLoading(false);
    }
  }, []);

  const saveScore = useCallback(async (name, points) => {
    await apiRequest("/scores/", {
      method: "POST",
      body: JSON.stringify({
        game: GAME_NAME,
        player: name,
        points,
        playedOn: formatDateNow()
      })
    });
  }, []);

  const stopGame = useCallback(() => {
    setGameRunning(false);
    setActiveTile(-1);
    if (intervalRef.current) {
      clearInterval(intervalRef.current);
      intervalRef.current = null;
    }
  }, []);

  const finishGame = useCallback(
    async (name) => {
      stopGame();
      const points = scoreRef.current;
      setGameMessage(`Round over. Score: ${points}.`);
      try {
        await saveScore(name, points);
        setGameMessage(`Round over. Score ${points} saved.`);
      } catch (error) {
        setGameMessage(`Score ${points} — could not save: ${error.message}`);
      }
      await loadTopScores();
    },
    [loadTopScores, saveScore, stopGame]
  );

  const handleStartRound = useCallback(() => {
    const name = requirePlayer();
    if (!name) return;

    stopGame();
    roundFinishedRef.current = false;
    setScore(0);
    scoreRef.current = 0;
    setTimeLeft(ROUND_SECONDS);
    setGameMessage("");
    setGameRunning(true);
    pickTile();

    intervalRef.current = setInterval(() => {
      setTimeLeft((prev) => {
        if (prev <= 0) {
          return 0;
        }
        const next = prev - 1;
        if (next <= 0) {
          if (!roundFinishedRef.current) {
            roundFinishedRef.current = true;
            if (intervalRef.current) {
              clearInterval(intervalRef.current);
              intervalRef.current = null;
            }
            finishGame(name);
          }
          return 0;
        }
        return next;
      });
    }, 1000);
  }, [finishGame, pickTile, requirePlayer, stopGame]);

  const handleTileClick = useCallback(
    (index) => {
      if (!gameRunning) return;
      if (index !== activeTile) return;

      setScore((prev) => {
        const next = prev + 1;
        scoreRef.current = next;
        return next;
      });
      pickTile();
    },
    [activeTile, gameRunning, pickTile]
  );

  const handleSendRating = useCallback(async () => {
    const name = requirePlayer();
    if (!name) return;
    if (Number.isNaN(ratingValue) || ratingValue < 0 || ratingValue > 5) {
      setGameMessage("Rating must be between 0 and 5.");
      return;
    }

    try {
      await apiRequest("/ratings/", {
        method: "POST",
        body: JSON.stringify({
          game: GAME_NAME,
          player: name,
          rating: ratingValue,
          ratedOn: formatDateNow()
        })
      });
      setGameMessage("Rating submitted.");
      await loadAverageRating();
    } catch (error) {
      setGameMessage(`Rating error: ${error.message}`);
    }
  }, [loadAverageRating, ratingValue, requirePlayer]);

  const handleSendComment = useCallback(async () => {
    const name = requirePlayer();
    if (!name) return;
    const text = commentText.trim();
    if (!text) {
      setGameMessage("Comment cannot be empty.");
      return;
    }

    try {
      await apiRequest("/comments/", {
        method: "POST",
        body: JSON.stringify({
          game: GAME_NAME,
          player: name,
          comment: text,
          datedOn: formatDateNow()
        })
      });
      setCommentText("");
      setGameMessage("Comment posted.");
      await loadComments();
    } catch (error) {
      setGameMessage(`Comment error: ${error.message}`);
    }
  }, [commentText, loadComments, requirePlayer]);

  const handleEnterGame = useCallback(() => {
    const name = player.trim();
    if (!name) return;
    setIntroOpen(false);
    setGameMessage("");
  }, [player]);

  useEffect(() => {
    if (introOpen) return;
    loadTopScores();
    loadAverageRating();
    loadComments();
  }, [introOpen, loadAverageRating, loadComments, loadTopScores]);

  useEffect(() => {
    if (introOpen) return;
    const id = setInterval(() => {
      loadComments();
    }, COMMENTS_POLL_MS);
    return () => clearInterval(id);
  }, [introOpen, loadComments]);

  useEffect(() => {
    return () => stopGame();
  }, [stopGame]);

  if (introOpen) {
    return (
      <div className="intro-backdrop" role="dialog" aria-modal="true" aria-labelledby="intro-title">
        <div className="intro-card">
          <p className="intro-badge">Arcade</p>
          <h1 id="intro-title" className="intro-title">
            TapTile
          </h1>
          <p className="intro-lead">
            Tap the highlighted tile before it moves. You have {ROUND_SECONDS} seconds — every correct tap adds a point.
          </p>
          <label className="intro-label">
            Player name
            <input
              className="intro-input"
              value={player}
              onChange={(e) => setPlayer(e.target.value)}
              maxLength={30}
              placeholder="Your name"
              autoFocus
              onKeyDown={(e) => e.key === "Enter" && handleEnterGame()}
            />
          </label>
          <button type="button" className="btn btn-primary intro-cta" onClick={handleEnterGame} disabled={!player.trim()}>
            Continue
          </button>
          <p className="intro-hint">Leaderboard and comments load from the server. Configure API URL via <code>VITE_API_BASE_URL</code>.</p>
        </div>
      </div>
    );
  }

  return (
    <div className="app-root">
      <div className="app-bg" aria-hidden="true" />

      <div className="app-shell">
        <main className="app-main">
          <header className="app-header">
            <div>
              <h1 className="app-title">TapTile</h1>
              <p className="app-subtitle">Hi, {player.trim() || "player"}. Tap green tiles as fast as you can.</p>
            </div>
            <button
              type="button"
              className="btn btn-ghost"
              onClick={() => {
                stopGame();
                setScore(0);
                scoreRef.current = 0;
                setTimeLeft(ROUND_SECONDS);
                setGameMessage("");
                setIntroOpen(true);
              }}
            >
              Change player
            </button>
          </header>

          <section className="panel game-panel">
            <div className="game-toolbar">
              <div className="stat-pills">
                <span className="stat-pill">
                  Score <strong>{score}</strong>
                </span>
                <span className="stat-pill">
                  Time <strong>{timeLeft}s</strong>
                </span>
              </div>
              <button type="button" className="btn btn-primary" onClick={handleStartRound} disabled={gameRunning}>
                {gameRunning ? "Playing…" : "Start round"}
              </button>
            </div>

            <div className="board" aria-label="Game board">
              {boardIndices.map((index) => (
                <button
                  key={index}
                  type="button"
                  className={`tile ${activeTile === index ? "active" : ""}`}
                  onClick={() => handleTileClick(index)}
                  aria-pressed={activeTile === index}
                />
              ))}
            </div>
            {gameMessage ? <p className="game-toast">{gameMessage}</p> : null}
          </section>

          <div className="app-lower">
            <section className="panel">
              <div className="panel-head">
                <h2 className="panel-title">Top 10</h2>
                <button type="button" className="btn btn-sm btn-secondary" onClick={loadTopScores}>
                  Refresh
                </button>
              </div>
              <ul className="leader-list">
                {scores.length === 0 ? (
                  <li className="leader-empty">No scores yet.</li>
                ) : (
                  scores.map((item, idx) => (
                    <li key={item.id ?? `${item.player}-${idx}`} className="leader-row">
                      <span className="leader-rank">{idx + 1}</span>
                      <span className="leader-name">{item.player}</span>
                      <span className="leader-points">{item.points}</span>
                    </li>
                  ))
                )}
              </ul>
            </section>

            <section className="panel">
              <h2 className="panel-title">Rating</h2>
              <p className="rating-avg">
                Average: <strong>{avgRating}</strong> / 5
              </p>
              <div className="rating-row">
                <input
                  className="input-num"
                  type="number"
                  min={0}
                  max={5}
                  value={ratingValue}
                  onChange={(e) => setRatingValue(Number(e.target.value))}
                />
                <button type="button" className="btn btn-secondary" onClick={handleSendRating}>
                  Submit rating
                </button>
              </div>
            </section>
          </div>
        </main>

        <aside className="comments-dock" aria-label="Comments">
          <div className="comments-glass">
            <div className="comments-header">
              <h2 className="comments-title">Comments</h2>
              <span className={`comments-live ${commentsLoading ? "is-pulse" : ""}`} title="Updates every few seconds">
                Live
              </span>
            </div>

            <div className="comments-compose">
              <textarea
                className="comments-textarea"
                rows={3}
                maxLength={250}
                value={commentText}
                onChange={(e) => setCommentText(e.target.value)}
                placeholder="Write a comment…"
              />
              <button type="button" className="btn btn-primary btn-block" onClick={handleSendComment}>
                Post
              </button>
            </div>

            {commentsError ? <p className="comments-err">{commentsError}</p> : null}

            <ul className="comments-feed">
              {comments.length === 0 && !commentsLoading ? (
                <li className="comments-empty">No comments yet.</li>
              ) : (
                comments.map((item) => (
                  <li key={item.id} className="comment-item">
                    <span className="comment-author">{item.player}</span>
                    <p className="comment-body">{item.comment}</p>
                  </li>
                ))
              )}
            </ul>
          </div>
        </aside>
      </div>
    </div>
  );
}
