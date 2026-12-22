package week3;

public class ArcheryCompetitor extends Competitor {
    private final String bowType;

    public ArcheryCompetitor(String name, String bowType) {
        super(name);
        this.bowType = bowType;
    }
    public double getOverallScore() {
        return 8.5;
    }
    public String getFullDetails() {
        return super.getFullDetails() + ", bow: " + bowType;
    }
    public String getBowType() {
        return bowType;
    }
}