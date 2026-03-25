package code.challenge.scorebaord;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Match {
    private String homeTeam;
    private Integer homeScore;
    private String awayTeam;
    private Integer awayScore;
    private long startOrder;

    public Match(String homeTeam, String awayTeam) {
        this(homeTeam, awayTeam, -1);
    }

    public Match(String homeTeam, String awayTeam, long startOrder) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeScore = 0;
        this.awayScore = 0;
        this.startOrder = startOrder;
    }

    public int getTotalScore() {
        return homeScore + awayScore;
    }
}
