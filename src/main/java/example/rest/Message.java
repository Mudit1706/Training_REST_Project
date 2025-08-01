package example.rest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Message {
	private String content;
	private LocalDateTime deliveredOn;

	public Message() {
		content = "Happy New Year";
		deliveredOn = LocalDateTime.of(LocalDate.of(2025, 1, 1), LocalTime.of(0, 0));
	}

	public Message(String content, LocalDateTime deliveredOn) {
		super();
		this.content = content;
		this.deliveredOn = deliveredOn;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public LocalDateTime getDeliveredOn() {
		return deliveredOn;
	}

	public void setDeliveredOn(LocalDateTime deliveredOn) {
		this.deliveredOn = deliveredOn;
	}
	
}
