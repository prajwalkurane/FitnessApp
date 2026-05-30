package com.tracker.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Workout 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	private String workoutName;
	private String workoutType;
	private int duration;
	private String date;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getWorkoutName() {
		return workoutName;
	}
	public void setWorkoutName(String workoutName) {
		this.workoutName = workoutName;
	}
	public String getWorkoutType() {
		return workoutType;
	}
	public void setWorkoutType(String workoutType) {
		this.workoutType = workoutType;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	@Override
	public String toString() {
		return "Workout [id=" + id + ", workoutName=" + workoutName + ", workoutType=" + workoutType + ", duration="
				+ duration + ", date=" + date + "]";
	}
	public Workout(int id, String workoutName, String workoutType, int duration, String date) {
		super();
		this.id = id;
		this.workoutName = workoutName;
		this.workoutType = workoutType;
		this.duration = duration;
		this.date = date;
	}
	public Workout() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
