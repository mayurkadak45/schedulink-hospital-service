package com.schedulink.hospital.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageResponse {
	private String message;
	private LocalDateTime timestamp=LocalDateTime.now();
	
	public MessageResponse(String message) {
		this.message=message;
	}
}
