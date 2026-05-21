package com.tap.models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	private Map<Integer,CartItem> items;
	
	
	public Cart() {
		this.items=new HashMap<>();
		
		
	}
	public Map<Integer,CartItem> getItems(){
		return items;
	}
	public double getToalPrice() {
		double totalPrice=0.0;
		for (CartItem item : items.values()) {
			 totalPrice=totalPrice+item.getQuantity()*item.getPrice();
			
			
		}
		return totalPrice;
	}
	
	
	
	
	
	
	
	public void addItem(CartItem item) {
		int itemid=item.getId();
		if(items.containsKey(itemid)) {
			CartItem existingitem=items.get(itemid);
//			int newQuty=item.getQuantity();
//			int oldQty=existingitem.getQuantity();
//			int sumQty=newQuty+oldQty;
			existingitem.setQuantity(existingitem.getQuantity()+item.getQuantity());
			
			
			
			
		}else {
			items.put(itemid, item);
		}
		
	} 
	public void updateItem(int itemId,int quantity) {
		if(items.containsKey(itemId)) {
			if(quantity<=0) {
				items.remove(itemId);
			}
			else {
				CartItem existingCartItem=items.get(itemId);
				existingCartItem.setQuantity(quantity);
				
			}
		}
		
	}
	public void removeItem(int itemId) {
		items.remove(itemId);
		
	}
	

}
