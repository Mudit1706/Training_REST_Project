package example.rest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //marks the class as an Implementation Class for REST Endpoints
public class RestImpl {
	//meant for exposing REST endpoints
	
	//Endpoint: /do-greet -> Response: "Welcome to REST"
	@RequestMapping("/do-greet") //marks method as Request Handling Method
	public String doGreet() {
		return "Welcome to REST!";
	}
	
	//Endpoint: /get-message -> Response Message Object (content, deliveredOn)
	@RequestMapping("/get-message")
	public Message getMessage() {
		return new Message();
	}
	
	//Endpoint: /get-all-messages -> Response Message Objects
	@RequestMapping("/get-all-messages")
		public List<Message> getAllMessages() {
			Message msg = new Message();
			Message msg2 = new Message("Bye 2024", LocalDateTime.of(LocalDate.of(2024, 12, 31), LocalTime.of(23, 59, 59)));
			Message msg3 = new Message("Testing Message", LocalDateTime.of(LocalDate.of(2025, 02, 12), LocalTime.of(15, 0)));
			List<Message> listOfMessages = List.of(msg, msg2, msg3);
			return listOfMessages;
			
		}
		
}
