package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserEntity;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository repository;

	// POST
	public UserEntity saveUser(UserEntity user) {

        return repository.save(user);

    }
	
	// GET ALL
	public List<UserEntity> getAllUsers() {
		return repository.findAll();
	}
	
	// GET BY ID
	public UserEntity getUserById(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	// UPDATE
	public UserEntity updateUser(Long id, UserEntity user) {

	    UserEntity existingUser = repository.findById(id).orElse(null);

	    if(existingUser != null) {

	        existingUser.setName(user.getName());
	        existingUser.setEmail(user.getEmail());

	        return repository.save(existingUser);

	    }

	    return null;

	}
	
	// DELETE
	public String deleteUser(Long id) {

	    repository.deleteById(id);

	    return "User Deleted Successfully";

	}

}
