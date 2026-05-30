package com.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tracker.model.DietPlan;

public interface dietRepo extends JpaRepository<DietPlan, Integer>
{

}
