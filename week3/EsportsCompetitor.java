package week3;

public class EsportsCompetitor extends Competitor {
    private final String gamePlayed;

    public EsportsCompetitor(String name, String gamePlayed) {
        super(name);
        this.gamePlayed = gamePlayed;
    }
    public double getOverallScore() {
        return 9.0;
    }
    public String getFullDetails() {
        return super.getFullDetails() + ", game: " + gamePlayed;
    }
    public String getGamePlayed() {
        return gamePlayed;
    }
}