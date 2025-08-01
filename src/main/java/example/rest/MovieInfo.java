package example.rest;

public class MovieInfo {
	
	private String title;
	private String genre;
	
	public MovieInfo() {
		// TODO Auto-generated constructor stub
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	@Override
	public String toString() {
		return "MovieInfo [title=" + title + ", genre=" + genre + "]";
	}	

}
