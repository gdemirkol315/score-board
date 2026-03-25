package code.challenge.scorebaord;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class LiveFootballScoreBoard {

    private List<Match> matches = new ArrayList<>();


    public Match startMatch(String homeTeamName, String awayTeamName) {
        Match match = new Match (homeTeamName, awayTeamName);
        matches.add(match);
        return match;
    }

    public void updateScore(Integer homeScore, Integer awayScore) {
    }

    public void finishMatch(Match match) {
    }

    public List<Match> getLiveMatchesSorted() {
        return List.of();
    }
}
