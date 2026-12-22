package week3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        XXXCompetitor advanced =
                new AdvancedCompetitor(1, "Abhiyan", "Budhathoki");
        advanced.setCountry("Nepal"); 
        System.out.println("Name: " + advanced.getFirstName()
                + " " + advanced.getLastName());
        System.out.println("Id: " + advanced.getCompetitorId());
        System.out.println("Level: " + advanced.getLevel());
        System.out.println("Country: " + advanced.getCountry());
        System.out.println("Advanced score: " + advanced.getOverallScore());

        double[] scores = {8.0, 9.0, 10.0};
        double[] weights;

        if (advanced.getLevel().equals("Beginner")) {
            weights = new double[] {1.0, 1.0, 1.0};
        } else if (advanced.getLevel().equals("Intermediate")) {
            weights = new double[] {1.0, 2.0, 2.0};
        } else {
            weights = new double[] {1.0, 2.0, 3.0};
        }
        System.out.println("Average score: "
                + advanced.getOverallScore(scores));
        System.out.println("Weighted average: "
                + advanced.getOverallScore(scores, weights));
        if (advanced instanceof AdvancedCompetitor) {
            ((AdvancedCompetitor) advanced).extraTraining();
        }
        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();

        Competitor archery = new ArcheryCompetitor("Maya", "Recurve");
        System.out.println("\nArchery score: " + archery.getOverallScore());

        if (archery instanceof ArcheryCompetitor) {
            ArcheryCompetitor archer = (ArcheryCompetitor) archery;
            System.out.println("Bow: " + archer.getBowType());
        }
        ArrayList<Competitor> competitors = new ArrayList<>();
        competitors.add(new ArcheryCompetitor("Maya", "Recurve"));
        competitors.add(new EsportsCompetitor("Leo", "Rocket League"));
        competitors.add(new ShootingCompetitor("Anika", "Air rifle"));

        System.out.println("\nAll competitor details:");
        for (Competitor competitor : competitors) {
            System.out.println(competitor.getFullDetails());

            if (competitor instanceof ArcheryCompetitor) {
                ArcheryCompetitor archer =
                        (ArcheryCompetitor) competitor;
                System.out.println("Bow: " + archer.getBowType());
            } else if (competitor instanceof EsportsCompetitor) {
                EsportsCompetitor gamer =
                        (EsportsCompetitor) competitor;
                System.out.println("Game: " + gamer.getGamePlayed());
            } else if (competitor instanceof ShootingCompetitor) {
                ShootingCompetitor shooter =
                        (ShootingCompetitor) competitor;
                System.out.println("Equipment: " + shooter.getEquipment());
            }
        }
        Competitor esports =
                new EsportsCompetitor("Leo", "Rocket League");

        if (esports instanceof EsportsCompetitor) {
            EsportsCompetitor gamer = (EsportsCompetitor) esports;
            System.out.println("\nGame played: " + gamer.getGamePlayed());
        }
        Competitor actualArcher =
                new ArcheryCompetitor("Maya", "Recurve");
        try {
            EsportsCompetitor wrongCast =
                    (EsportsCompetitor) actualArcher;
            System.out.println(wrongCast.getGamePlayed());
        } catch (ClassCastException e) {
            System.out.println(
                    "\nCaught ClassCastException: an ArcheryCompetitor "
                    + "cannot be cast to EsportsCompetitor.");
        }
    }
}