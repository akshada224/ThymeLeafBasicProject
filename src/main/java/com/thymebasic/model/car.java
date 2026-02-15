package com.thymebasic.model;

public class car {

	private int id;
	private String name;
	private String Brand;
	private String colour;
	private int price;
	
	public car() {
		
	}

	public car(int id, String name, String brand, String colour, int price) {
		
		this.id = id;
		this.name = name;
		this.Brand = brand;
		this.colour = colour;
		this.price = price;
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

	public String getBrand() {
		return Brand;
	}

	public void setBrand(String brand) {
		Brand = brand;
	}

	public String getColour() {
		return colour;
	}

	public void setColour(String colour) {
		this.colour = colour;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
	
	
	
	
	
	
}
