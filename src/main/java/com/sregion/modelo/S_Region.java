package com.sregion.modelo;

import java.io.Serializable;

public class S_Region implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private int id;
	private String name;
	
	//CONSTRUCTORS
	public S_Region() {
		super();
		// TODO Auto-generated constructor stub
	}
	public S_Region(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	//GETTERS AND SETTERS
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
	
	

}

