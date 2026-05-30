package com.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tracker.model.User;

public interface userRepo extends JpaRepository<User, Integer>
{
	User findByEmail(String email);
}
