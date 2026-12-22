package week3;

public class ShootingCompetitor extends Competitor {
    private final String equipment;

    public ShootingCompetitor(String name, String equipment) {
        super(name);
        this.equipment = equipment;
    }
    public double getOverallScore() {
        return 8.0;
    }
    public String getFullDetails() {
        return super.getFullDetails() + ", equipment: " + equipment;
    }
    public String getEquipment() {
        return equipment;
    }
}