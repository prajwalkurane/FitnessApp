package com.tracker.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Goal
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int G_id;

	private String goalTitle;
	private int targetValue;
	private int progress;
	
	
	public int getG_id() {
		return G_id;
	}
	public String getGoalTitle() {
		return goalTitle;
	}
	public void setGoalTitle(String goalTitle) {
		this.goalTitle = goalTitle;
	}
	public int getTargetValue() {
		return targetValue;
	}
	public void setTargetValue(int targetValue) {
		this.targetValue = targetValue;
	}
	public int getProgress() {
		return progress;
	}
	public void setProgress(int progress) {
		this.progress = progress;
	}
	public void setG_id(int g_id) {
		G_id = g_id;
	}
	@Override
	public String toString() {
		return "Goal [G_id=" + G_id + ", goalTitle=" + goalTitle + ", targetValue=" + targetValue + ", progress="
				+ progress + "]";
	}
	public Goal(int g_id, String goalTitle, int targetValue, int progress) {
		super();
		G_id = g_id;
		this.goalTitle = goalTitle;
		this.targetValue = targetValue;
		this.progress = progress;
	}
	public Goal() {
		super();
	}
}
