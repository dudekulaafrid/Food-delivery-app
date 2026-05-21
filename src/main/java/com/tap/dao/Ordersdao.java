package com.tap.dao;

import java.util.List;

import com.tap.models.Orders;

public interface Ordersdao {
	int addOrders(Orders order);
	Orders getorders(int id);
	void updateOrder(Orders order);
	void deleteOrder(int id);
	List<Orders>getAllOrders();
	

}
