package com.ty;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Subject {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private int id;
    private String name;
    private int cost;
    private String Duration;
	public Subject(int id, String name, int cost, String duration) {
		super();
		this.id = id;
		this.name = name;
		this.cost = cost;
		Duration = duration;
		
	}
	public Subject() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	public String getDuration() {
		return Duration;
	}
	public void setDuration(String duration) {
		Duration = duration;
	}
	@ManyToOne
	private Trainer trainer;
	public Trainer getTrainer() {
		return trainer;
	}
	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	} 
		
	
    

}
