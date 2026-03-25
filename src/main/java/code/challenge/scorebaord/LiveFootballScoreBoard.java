package code.challenge.scorebaord;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Getter
public class LiveFootballScoreBoard {

    private List<Match> matches = new ArrayList<>();
    private long matchCounter = 0;

    public Match startMatch(String homeTeamName, String awayTeamName) {
        validateTeamNames(homeTeamName, awayTeamName);
        validateNoDuplicateMatch(homeTeamName, awayTeamName);

        Match match = new Match(homeTeamName, awayTeamName, matchCounter++);
        matches.add(match);
        return match;
    }

    public void updateScore(int homeScore, int awayScore) {
        if (matches.isEmpty()) {
            throw new IllegalStateException("No active match to update");
        }
        if (homeScore < 0 || awayScore < 0) {
            throw new IllegalArgumentException("Scores cannot be negative");
        }

        Match mostRecentMatch = matches.get(matches.size() - 1);
        mostRecentMatch.setHomeScore(homeScore);
        mostRecentMatch.setAwayScore(awayScore);
    }

    public void finishMatch(Match match) {
        if (!matches.contains(match)) {
            throw new IllegalArgumentException("Match not found on scoreboard");
        }
        matches.remove(match);
    }

    public List<Match> getLiveMatchesSorted() {
        return matches.stream()
                .sorted(Comparator
                        .comparingInt(Match::getTotalScore).reversed()
                        .thenComparing(Match::getStartOrder, Comparator.reverseOrder()))
                .toList();
    }

    private void validateTeamNames(String homeTeamName, String awayTeamName) {
        if (homeTeamName.equals(awayTeamName)) {
            throw new IllegalArgumentException("Home and away teams cannot be the same");
        }
    }

    private void validateNoDuplicateMatch(String homeTeamName, String awayTeamName) {
        boolean duplicateExists = matches.stream()
                .anyMatch(m -> m.getHomeTeam().equals(homeTeamName) && m.getAwayTeam().equals(awayTeamName));
        if (duplicateExists) {
            throw new IllegalArgumentException("Match between these teams already exists");
        }
    }
}
