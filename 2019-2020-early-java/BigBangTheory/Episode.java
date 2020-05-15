
public class Episode {
	private String name;
	private String airdate;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAirdate() {
		return airdate;
	}
	public void setAirdate(String airdate) {
		this.airdate = airdate;
	}
	public String toString() {
		return airdate + "\t" + name;
	}
	
	
}
