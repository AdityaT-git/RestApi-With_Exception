package com.jsp.restapiwithexception.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Pen {

	@Id
	private int id;
	private String color;
	private double price;
	
	public Pen() {
		// TODO Auto-generated constructor stub
	}

	public Pen(int id, String color, double price) {
		super();
		this.id = id;
		this.color = color;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Pen [id=" + id + ", color=" + color + ", price=" + price + "]";
	}
	
	
}
