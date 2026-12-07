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
}
