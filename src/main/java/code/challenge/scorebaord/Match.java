package code.challenge.scorebaord;

import lombok.Getter;

import java.util.Date;

@Getter
public class Match {
    private String homeTeam;
    private Integer homeScore;
    private String awayTeam;
    private Integer awayScore;
    private Date creationTime;

    public Match(String homeTeam, String awayTeam) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
    }
}
