
public class BigBang {
	private String name;
	private Rating rating;
	private Episode[] episodes;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Rating getRating() {
		return rating;
	}
	public void setRating(Rating rating) {
		this.rating = rating;
	}
	public Episode[] getEpisodes() {
		return episodes;
	}
	public void setEpisodes(Episode[] episodes) {
		this.episodes = episodes;
	}
	public String toString() {
		StringBuilder answer = new StringBuilder( name );
		answer.append( "\n" + rating.toString() );
		for ( Episode e : episodes ) {
			answer.append( "\n" + e.toString() );
		}
		return answer.toString();		
	}
	
}
