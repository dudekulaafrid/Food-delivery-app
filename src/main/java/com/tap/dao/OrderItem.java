package com.tap.dao;

import java.util.List;

import com.tap.models.OrderItems;

public interface OrderItem {
	int addOrderItem(OrderItems orderitem);
	OrderItems getItems(int id);
	void updateorderitem(OrderItems orderitem);
	void deleteorderitem(int id);
	List<OrderItems>allorderitems();
	
	
	
	

}
