package code.challenge.scorebaord;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Match {
    private String homeTeam;
    private Integer homeScore;
    private String awayTeam;
    private Integer awayScore;
    private Date creationTime;

    public Match(String homeTeam, String awayTeam) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeScore = 0;
        this.awayScore = 0;
        this.creationTime = new Date();
    }

    public int getTotalScore() {
        return homeScore + awayScore;
    }
}
