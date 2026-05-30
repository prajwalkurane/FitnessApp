package com.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tracker.model.BMI_Record;

public interface bmiRepo extends JpaRepository<BMI_Record, Integer> {

}
