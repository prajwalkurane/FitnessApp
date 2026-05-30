package com.tracker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tracker.model.User;
import com.tracker.repository.userRepo;

@Service
public class userService 
{
@Autowired
userRepo repo;

public User register(User user) {
	return repo.save(user);
}

public User login(String email,String password)
{
	User user =repo.findByEmail(email);
	
	if(user != null && user.getPassword().equals(password)) {
		return user;
	}
return null;
}
}
