package Week_3_Workshop;



public class Main {

    public static void main(String[] args) {
        XXXCompetitor x = new XXXCompetitor("Aayush", "ghimire");
        x.setCompetitorID(1);
        x.setLevel("Junior");
        x.setCountry("Nepal");
        System.out.println("Name :" + x.getFirstName() + " " + x.getLastName());
        System.out.println("Id: " + x.getCompetitorID());
        System.out.println("Level: " + x.getLevel());
        System.out.println("Country: " + x.getCountry());
        System.out.println("Score: " + x.getOverallScore());

    }
}
