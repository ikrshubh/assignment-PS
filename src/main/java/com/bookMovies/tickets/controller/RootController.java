package com.bookMovies.tickets.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {

	@GetMapping("/")
	public Map<String, Object> root() {
		return Map.of(
			"status", "ok",
			"message", "Movie Booking API is running",
			"docs", "/swagger-ui/index.html"
		);
	}
}
