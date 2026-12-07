package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserEntity;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	/*
	@GetMapping
	public String getUsers() {
		return "Hello World!...";
	}
	*/
	
	/*
	@GetMapping
	public List<User> getUsers() {
		return Arrays.asList(new User(1L, "John", "john@gmail.com"), new User(2L, "Dao", "dao@gmail.com"));
	}
	*/
	
	@Autowired
	private UserService service;
	
	@PostMapping
    public UserEntity saveUser(@RequestBody UserEntity user) {

        return service.saveUser(user);

    }
	
	@GetMapping
	public List<UserEntity> getAllUsers() {
	    return service.getAllUsers();
	}
	
	@GetMapping("/{id}")
	public UserEntity getUserById(@PathVariable Long id) {
	    return service.getUserById(id);
	}
	
	@PutMapping("/{id}")
	public UserEntity updateUser(@PathVariable Long id,
	        @RequestBody UserEntity user) {

	    return service.updateUser(id, user);

	}
	
	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) {

	    return service.deleteUser(id);

	}
	
}
