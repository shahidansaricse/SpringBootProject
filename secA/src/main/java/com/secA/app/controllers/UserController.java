package com.secA.app.controllers;

import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.secA.app.dto.UserLoginDTO;
import com.secA.app.dto.UserLoginResDTO;
import com.secA.app.models.User;
import com.secA.app.repositories.UserRepository;

@RestController
public class UserController {
	@Autowired
	UserRepository repo;
	private String lDTO;
	
	@PostMapping("/user/register")
	public String createUser(@RequestBody User newUser) {
		try {
		repo.register(newUser);
		return "Registration Successful.";
		}
		catch(Exception e) {
			return "Registration Failed.";
		}
	}
	@GetMapping("/user/showall")
	public ArrayList<User> showAll(){
		return repo.viewAll();
	}
	@GetMapping("/user/showone/{id}")
	public User showOne(@PathVariable long id) {
		return repo.viewOne(id);
	}
	
	@PostMapping("/user/login/{id}")
	public String login(@PathVariable UserLoginDTO uDTO ) {
		
		User user = repo.login(uDTO.getId(), uDTO.getEmail(), uDTO.getPass());
		if(user != null) {
			UserLoginResDTO lDto = new UserLoginResDTO(HttpStatus.OK, "name", "email", 1, "gender");
			return lDTO;
		}
		return "Login Failed.";
	}

}
