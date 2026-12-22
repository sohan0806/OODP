package week3;

public class AdvancedCompetitor extends XXXCompetitor {

    public AdvancedCompetitor(int id, String firstName, String lastName) {
        super(id, firstName, lastName);
        setLevel("Advanced");
    }
    public double getOverallScore() {
        return 10.0;
    }
    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
    }
}