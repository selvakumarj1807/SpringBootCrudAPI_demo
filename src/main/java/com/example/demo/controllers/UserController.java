package com.example.demo.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.User;

@RestController
@RequestMapping("/api/users")
public class UserController {
	/*
	@GetMapping
	public String getUsers() {
		return "Hello World!...";
	}
	*/
	
	
	@GetMapping
	public List<User> getUsers() {
		return Arrays.asList(new User(1L, "John", "john@gmail.com"), new User(2L, "Dao", "dao@gmail.com"));
	}
}
