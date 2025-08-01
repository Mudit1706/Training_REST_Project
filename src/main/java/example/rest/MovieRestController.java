package example.rest;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class MovieRestController {

//	@RequestMapping("movie-api") //by default GET Request
	@GetMapping("movie-api")
	public Collection<Movie> getMovies(){
		return MovieRepo.getAllMovies();
	}
	
	// when place holder and variable name differ
//	@RequestMapping("movie-api/{movie_id}")
//	public Movie getOneMovie(@PathVariable("movie_id") Integer movieId){
//		return MovieRepo.getAMovie(movieId);
//	}

//	@RequestMapping("movie-api/{movieId}")
	@GetMapping("movie-api/{movieId}")
	public Movie getOneMovie(@PathVariable Integer movieId){
		Movie loadedMovie = MovieRepo.getAMovie(movieId);
		if(loadedMovie == null)
			throw new MovieNotFoundException("Movie with provided ID doesnot exists");
		return loadedMovie ;
	}
	
//	@RequestMapping("movie-api/genre/{genre_name}")
	@GetMapping("movie-api/genre/{genre_name}")
	public Collection<Movie> getGenreMovie(@PathVariable("genre_name") String genre){
//		Collection<Movie> movieCollection = MovieRepo.getAllMovies();
//		Stream<Movie> filteredStream = movieCollection.stream().filter(currentMovie -> currentMovie.getGenre().toLowerCase().equals(genre.toLowerCase()));
//		return filteredStream.collect(Collectors.toList());
		return MovieRepo.getAllMovies().stream()
				.filter(currentMovie -> currentMovie.getGenre().toLowerCase().equals(genre.toLowerCase()))
				.collect(Collectors.toList());
	}
	
//	@RequestMapping(value = "/movie-api", method = RequestMethod.POST)
	@PostMapping("/movie-api")
	public void addNewMovie(@RequestBody Movie newMovie){
		System.out.println("Received Movie: " + newMovie);
		MovieRepo.createNewMovie(newMovie);
		/* RequestBody - Fetch data from body of HTTP and store it into Java Object */
	}
	
	@PutMapping("/movie-api")
	public void updateMovie(@RequestBody Movie newMovieData){
		System.out.println("Received Movie: " + newMovieData);
		MovieRepo.updateMovie(newMovieData);
	}
	
	@DeleteMapping("/movie-api/{id}")
	public void delMovie(@PathVariable Integer id) {
		System.out.println("Movie Entry Deleted for: " + MovieRepo.getAMovie(id));
		MovieRepo.deleteMovie(id);
	}
	
	@PostMapping("/movie-info")
	public void acceptMovieInfo(@RequestBody MovieInfo movieInfoRef) {
		System.out.println(movieInfoRef); 
		//extend as required
	}
}
