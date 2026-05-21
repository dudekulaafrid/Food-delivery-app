package com.tap.models;

public class Menu {
	
	private int menu_id;
	private int restaurent_id;
	private String name;
	private String description;
	private int price;
	private int rating;
	private String image;
	private String type;
	private Boolean isAvilable;
	
	
	
	public Menu(){
		
	}



	public Menu(int menu_id, int restaurent_id, String name, String description, int price, int rating, String image,
			String type, Boolean isAvilable) {
		super();
		this.menu_id = menu_id;
		this.restaurent_id = restaurent_id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.rating = rating;
		this.image = image;
		this.type = type;
		this.isAvilable = isAvilable;
	}



	public int getMenu_id() {
		return menu_id;
	}



	public void setMenu_id(int menu_id) {
		this.menu_id = menu_id;
	}



	public int getRestaurent_id() {
		return restaurent_id;
	}



	public void setRestaurent_id(int restaurent_id) {
		this.restaurent_id = restaurent_id;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getDescription() {
		return description;
	}



	public void setDescription(String description) {
		this.description = description;
	}



	public int getPrice() {
		return price;
	}



	public void setPrice(int price) {
		this.price = price;
	}



	public int getRating() {
		return rating;
	}



	public void setRating(int rating) {
		this.rating = rating;
	}



	public String getImage() {
		return image;
	}



	public void setImage(String image) {
		this.image = image;
	}



	public String getType() {
		return type;
	}



	public void setType(String type) {
		this.type = type;
	}



	public Boolean getIsAvilable() {
		return isAvilable;
	}



	public void setIsAvilable(Boolean isAvilable) {
		this.isAvilable = isAvilable;
	}



	@Override
	public String toString() {
		return "Menu [menu_id=" + menu_id + ", restaurent_id=" + restaurent_id + ", name=" + name + ", description="
				+ description + ", price=" + price + ", rating=" + rating + ", image=" + image + ", type=" + type
				+ ", isAvilable=" + isAvilable + "]";
	}
	
	

}
