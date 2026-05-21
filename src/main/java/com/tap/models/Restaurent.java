package com.tap.models;

import java.time.LocalDateTime;

public class Restaurent {
	
	private int restaurantId;
	private String name;
	private int adminId;
	private String address;
	private String cuisine;
	private int rating;
	private LocalDateTime eta;
	private String image_url;
	private Boolean isAvailable;
	private Boolean isAvilable;
	
	
	public Restaurent() {
		
	}


	public Restaurent(int restaurantId, String name, int adminId, String address, String cuisine, int rating,
			LocalDateTime eta,String image_url, Boolean isAvailable) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.adminId = adminId;
		this.address = address;
		this.cuisine = cuisine;
		this.rating = rating;
		this.eta = eta;
		this.image_url=image_url;
		
		
		this.isAvailable = isAvailable;
	}


	public int getRestaurantId() {
		return restaurantId;
	}


	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getAdminId() {
		return adminId;
	}


	public void setAdminId(int adminId) {
		this.adminId = adminId;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getCuisine() {
		return cuisine;
	}


	public void setCuisine(String cuisine) {
		this.cuisine = cuisine;
	}


	public int getRating() {
		return rating;
	}


	public void setRating(int rating) {
		this.rating = rating;
	}


	public LocalDateTime getEta() {
		return eta;
	}


	public void setEta(LocalDateTime eta) {
		this.eta = eta;
	}


	public String getImage_url() {
		return image_url;
	}


	public void setImage_url(String image_url) {
		this.image_url = image_url;
	}


	public Boolean getIsAvailable() {
		return isAvailable;
	}


	public void setIsAvilable(Boolean isAvilable) {
		this.isAvilable = isAvilable;
	}


	@Override
	public String toString() {
		return "Restaurent [restaurantId=" + restaurantId + ", name=" + name + ", adminId=" + adminId + ", address="
				+ address + ", cuisine=" + cuisine + ", rating=" + rating + ", eta=" + eta + ", image_url=" + image_url
				+ ", isAvailable=" + isAvailable + "]";
	}
	

	
}
