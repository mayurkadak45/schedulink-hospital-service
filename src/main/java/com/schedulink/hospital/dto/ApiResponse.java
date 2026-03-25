package com.schedulink.hospital.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
	
	private String message;
	private LocalDateTime timestamp=LocalDateTime.now();
	private T data;
	
	public ApiResponse(String message, T data) {
		this.message=message;
		this.data=data;
	}

}
