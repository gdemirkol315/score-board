package model;

import code.challenge.scorebaord.LiveFootballScoreBoard;
import code.challenge.scorebaord.Match;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;


class LiveFootballScoreBoardTest {

    LiveFootballScoreBoard scoreBoard;

    @BeforeEach
    void init(){
        scoreBoard = new LiveFootballScoreBoard();
    }

    @Test
    void startMatch() {
        scoreBoard.startMatch("Austria","Japan");
        assertEquals(1, scoreBoard.getMatches().size());
    }
    
    @Test
    void updateScore() {
        Match match = scoreBoard.startMatch("Mexico", "Canada");
        scoreBoard.updateScore(0, 5);
        assertEquals(0, match.getHomeScore());
        assertEquals(5, match.getAwayScore());
    }

    @Test
    void finishMatch() {
        Match match = scoreBoard.startMatch("Germany", "France");
        scoreBoard.finishMatch(match);
        assertEquals(0, scoreBoard.getMatches().size());
    }

    @Test
    void getLiveMatchesSorted() {
        scoreBoard.startMatch("Mexico", "Canada");
        scoreBoard.updateScore(0, 5);

        scoreBoard.startMatch("Spain", "Brazil");
        scoreBoard.updateScore(10, 2);

        scoreBoard.startMatch("Germany", "France");
        scoreBoard.updateScore(2, 2);

        scoreBoard.startMatch("Uruguay", "Italy");
        scoreBoard.updateScore(6, 6);

        scoreBoard.startMatch("Argentina", "Australia");
        scoreBoard.updateScore(3, 1);

        List<Match> sorted = scoreBoard.getLiveMatchesSorted();

        assertEquals("Uruguay", sorted.get(0).getHomeTeam());
        assertEquals("Spain", sorted.get(1).getHomeTeam());
        assertEquals("Mexico", sorted.get(2).getHomeTeam());
        assertEquals("Argentina", sorted.get(3).getHomeTeam());
        assertEquals("Germany", sorted.get(4).getHomeTeam());
    }

    @Test
    void startMatchInitializesScoreToZero() {
        Match match = scoreBoard.startMatch("Mexico", "Canada");
        assertEquals(0, match.getHomeScore());
        assertEquals(0, match.getAwayScore());
    }

    @Test
    void startDuplicateMatchThrowsException() {
        scoreBoard.startMatch("Mexico", "Canada");
        assertThrows(IllegalArgumentException.class, () -> {
            scoreBoard.startMatch("Mexico", "Canada");
        });
    }

    @Test
    void startMatchWithSameTeamThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            scoreBoard.startMatch("Mexico", "Mexico");
        });
    }

    @Test
    void updateScoreWithNegativeValuesThrowsException() {
        scoreBoard.startMatch("Mexico", "Canada");
        assertThrows(IllegalArgumentException.class, () -> {
            scoreBoard.updateScore(-1, 5);
        });
    }

    @Test
    void finishNonExistentMatchThrowsException() {
        Match match = new Match("Mexico", "Canada");
        assertThrows(IllegalArgumentException.class, () -> {
            scoreBoard.finishMatch(match);
        });
    }

    @Test
    void updateScoreWithoutAnyMatchThrowsException() {
        assertThrows(IllegalStateException.class, () -> {
            scoreBoard.updateScore(1, 0);
        });
    }

    @Test
    void getLiveMatchesSortedReturnsEmptyListWhenNoMatches() {
        List<Match> sorted = scoreBoard.getLiveMatchesSorted();
        assertEquals(0, sorted.size());
    }
}