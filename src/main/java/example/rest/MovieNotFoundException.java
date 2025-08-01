package example.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND) //used to specify value for the response header 'status'
public class MovieNotFoundException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = -9193679303471956442L;

	public MovieNotFoundException(String errorMessage) {
		super(errorMessage);
	}
}
