package week3;

public class BeginnerCompetitor extends XXXCompetitor {

    public BeginnerCompetitor(int id, String firstName, String lastName) {
        super(id, firstName, lastName);
        setLevel("Beginner");
    }
    public double getOverallScore() {
        return 6.0;
    }
}