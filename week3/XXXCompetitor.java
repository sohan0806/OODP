package week3;

public class XXXCompetitor {
    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    public XXXCompetitor(int competitorID, String firstName, String lastName) {
        if (competitorID < 0) {
            throw new IllegalArgumentException(
                    "Competitor ID cannot be negative.");
        }
        this.competitorID = competitorID;
        this.name = new Name(firstName, lastName);
    }
    public int getCompetitorId() {
        return competitorID;
    }
    public Name getName() {
        return name;
    }
    public void setName(Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null.");
        }
        this.name = name;
    }
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level == null
                || (!level.equals("Beginner")
                && !level.equals("Intermediate")
                && !level.equals("Advanced"))) {
            throw new IllegalArgumentException(
                    "Level must be Beginner, Intermediate, or Advanced.");
        }
        this.level = level;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public String getFirstName() {
        return name.getFirstName();
    }
    public String getLastName() {
        return name.getLastName();
    }
    public double getOverallScore() {
        return 9.0;
    }
    public double getOverallScore(double[] scores) {
        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException(
                    "Provide at least one score.");
        }
        double total = 0;
        for (double score : scores) {
            total += score;
        }
        return total / scores.length;
    }
    public double getOverallScore(double[] scores, double[] weights) {
        if (scores == null || weights == null || scores.length == 0
                || scores.length != weights.length) {
            throw new IllegalArgumentException(
                    "Scores and weights must have the same nonzero length.");
        }
        double weightedTotal = 0;
        double totalWeight = 0;

        for (int i = 0; i < scores.length; i++) {
            if (weights[i] < 0) {
                throw new IllegalArgumentException(
                        "Weights cannot be negative.");
            }
            weightedTotal += scores[i] * weights[i];
            totalWeight += weights[i];
        }
        if (totalWeight == 0) {
            throw new IllegalArgumentException(
                    "At least one weight must be greater than zero.");
        }
        return weightedTotal / totalWeight;
    }
}