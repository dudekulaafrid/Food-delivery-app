package com.tap.models;

import java.sql.Timestamp;

public class Orders {
	private int order_id;
	private  int user_id;
	private  int restaurent_id;
	private  double total_amount;
	private Timestamp order_date;
	private  String address;
	private  String payment_method;
	private  String status;
	
	
	public Orders() {
		super();
	}
	
	
	public Orders(int order_id, int user_id, int restaurent_id, int total_amount, Timestamp order_date, String address,
			String payment_method, String status) {
		super();
		this.order_id = order_id;
		this.user_id = user_id;
		this.restaurent_id = restaurent_id;
		this.total_amount = total_amount;
		this.order_date = order_date;
		this.address = address;
		this.payment_method = payment_method;
		this.status = status;
	}
	public Orders(int order_id, int user_id, int restaurent_id, int total_amount, String address,String payment_method, String status) {
		super();
		this.order_id = order_id;
		this.user_id = user_id;
		this.restaurent_id = restaurent_id;
		this.total_amount = total_amount;
	
		this.address = address;
		this.payment_method = payment_method;
		this.status = status;
	}





	public int getOrder_id() {
		return order_id;
	}


	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}


	public int getUser_id() {
		return user_id;
	}


	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}


	public int getRestaurent_id() {
		return restaurent_id;
	}


	public void setRestaurent_id(int restaurent_id) {
		this.restaurent_id = restaurent_id;
	}


	public double getTotal_amount() {
		return total_amount;
	}


	public void setTotal_amount(double totalAmount) {
		this.total_amount = totalAmount;
	}


	public Timestamp getOrder_date() {
		return order_date;
	}


	public void setOrder_date(Timestamp order_date) {
		this.order_date = order_date;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getPayment_method() {
		return payment_method;
	}


	public void setPayment_method(String payment_method) {
		this.payment_method = payment_method;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	@Override
	public String toString() {
		return "Orders [order_id=" + order_id + ", user_id=" + user_id + ", restaurent_id=" + restaurent_id
				+ ", total_amount=" + total_amount + ", order_date=" + order_date + ", address=" + address
				+ ", payment_method=" + payment_method + ", status=" + status + "]";
	}

}
