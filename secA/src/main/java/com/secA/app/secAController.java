package com.secA.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class secAController {
	
	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome to the Sec A Spring boot application.";
	}
	@GetMapping("/login")
	public String login() {
		return "this is login page";
	}
	@PostMapping("/postreq")
	public String postReq(@RequestBody String name) {
		return "Welcome, " + name;
	}

}