package week3;

public class Competitor {
    private final String name;

    public Competitor(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public double getOverallScore() {
        return 7.0;
    }
    public String getFullDetails() {
        return "Competitor: " + name
                + ", score: " + getOverallScore();
    }
}