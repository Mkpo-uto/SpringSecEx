package com.mkpoutoe.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HelloController {

	@GetMapping("/greetings")
	public String greet(HttpServletRequest request) {
		return "Welcome to Mkpo-utoe " + request.getSession().getId();
	}
}
