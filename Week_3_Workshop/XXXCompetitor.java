package Week_3_Workshop;

public class XXXCompetitor {
	private int competitorID;
	private Name name;
	private String level;
	private String country;
	
	public XXXCompetitor(String firstName, String lastName) {
		name = new Name(firstName, lastName);
	}
	
	public void setCompetitorID(int id) {
		competitorID = id;
	}
	
	public void setLevel(String lv) {
		level =lv;
	}
	
	public void setCountry(String country) {
		this.country = country;
	}
	
	public int getCompetitorID() {
		return competitorID;
	}
	
	public String getCountry() {
		return country;

	}
	
	public String getLevel() {
		return level;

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

}
