package com.tap.models;

public class OrderItems {
	private int  order_itemid;
	private int order_id;
	private int menuId;
	private String  itemname;
	private int qty;
	private double total_price;
	
	public OrderItems(){
		super();
	}
	
	public OrderItems(int order_itemid, int order_id,double totalprice, String itemname, int qty, double totalprice2) {
		super();
		this.order_itemid = order_itemid;
		this.order_id = order_id;
		this.menuId=menuId;
		this.itemname = itemname;
		this.qty = qty;
		this.total_price = totalprice2;
	}

	public int getOrder_itemid() {
		return order_itemid;
	}

	public void setOrder_itemid(int order_itemid) {
		this.order_itemid = order_itemid;
	}

	public int getOrder_id() {
		return order_id;
	}

	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}

	public String getItemname() {
		return itemname;
	}

	public void setItemname(String itemname) {
		this.itemname = itemname;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public double getTotal_price() {
		return total_price;
	}

	public void setTotal_price(double total_price) {
		this.total_price = total_price;
	}

	@Override
	public String toString() {
		return "OrderItems [order_itemid=" + order_itemid + ", order_id=" + order_id + "menuId=" + menuId + ",itemname=" + itemname
				+ ", qty=" + qty + ", total_price=" + total_price + "]";
	}

	public int getMenuId() {
		return menuId;
	}

	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}

	
	
	
	
	
	

}
