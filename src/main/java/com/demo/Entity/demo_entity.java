package com.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class demo_entity {

	@Id
	private int id;
	private String name;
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
	@Override
	public String toString() {
		return "demo_entity [id=" + id + ", name=" + name + "]";
	}
	public demo_entity(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public demo_entity() {
		super();
		// TODO Auto-generated constructor stub
	}	
}
