package com.tracker.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class DietPlan 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int D_id;

	private String goalType;
	private String breakfast;
	private String lunch;
	private String dinner;
	
	public int getD_id() {
		return D_id;
	}
	public void setD_id(int d_id) {
		D_id = d_id;
	}
	public String getGoalType() {
		return goalType;
	}
	public void setGoalType(String goalType) {
		this.goalType = goalType;
	}
	public String getBreakfast() {
		return breakfast;
	}
	public void setBreakfast(String breakfast) {
		this.breakfast = breakfast;
	}
	public String getLunch() {
		return lunch;
	}
	public void setLunch(String lunch) {
		this.lunch = lunch;
	}
	public String getDinner() {
		return dinner;
	}
	public void setDinner(String dinner) {
		this.dinner = dinner;
	}
	@Override
	public String toString() {
		return "DietPlan [D_id=" + D_id + ", goalType=" + goalType + ", breakfast=" + breakfast + ", lunch=" + lunch
				+ ", dinner=" + dinner + "]";
	}
	public DietPlan(int d_id, String goalType, String breakfast, String lunch, String dinner) {
		super();
		D_id = d_id;
		this.goalType = goalType;
		this.breakfast = breakfast;
		this.lunch = lunch;
		this.dinner = dinner;
	}
	public DietPlan() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
