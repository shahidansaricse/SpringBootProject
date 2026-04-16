package com.secA.app.models;

import java.util.ArrayList;

public class Seller {
	public boolean isBanned() {
		return isBanned;
	}
	public void setBanned(boolean isBanned) {
		this.isBanned = isBanned;
	}
	
	private String name;
	private String GST;
	private long id;
	private String address;
	private ArrayList<Items> items;
	boolean isBanned;
	

	public Seller(String name, String GST, long id, String address, ArrayList<Items> items) {
		this.name = name;
		this.GST = GST;
		this.id = id;
		this.address = address;
		this.items = items;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGST() {
		return GST;
	}

	public void setGST(String gST) {
		GST = gST;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public ArrayList<Items> getItems() {
		return items;
	}

	public void setItems(ArrayList<Items> items) {
		this.items = items;
	}	
	
}
