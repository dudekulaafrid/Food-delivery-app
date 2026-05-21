package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItem;
import com.tap.models.OrderItems;
import com.tap.util.RestConnection;

public class OrderItemDaoImpl implements OrderItem{

	private static final String AddRestaurents = "insert into orderitem (orderitem, orderid,menuId, itemname, Qty, totalprice)"+"values(?,?,?,?,?,?)";
	private static final String getQuery = "select * from orderitem where orderitem=?";
	private static final String updateQuery = "update orderitem set Qty=? ,totalprice=? where orderitem=?";
	private static final String DeleteQuery = "delete from orderitem where orderitem=?";
	private static final String allorderitems = "select * from orderitem";

	@Override
	public int addOrderItem(OrderItems orderitem) {
		int res=0;
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(AddRestaurents)){
			pstmt.setInt(1, orderitem.getOrder_itemid());
			pstmt.setInt(2, orderitem.getOrder_id());
			pstmt.setInt(3,orderitem.getMenuId());
			pstmt.setString(4, orderitem.getItemname());
			pstmt.setInt(5, orderitem.getQty());
			pstmt.setDouble(6, orderitem.getTotal_price());
			res=pstmt.executeUpdate();
		


		}
		catch(Exception e) {
			e.printStackTrace();
		}

		return res;
	}

	@Override
	public OrderItems getItems(int id) {
		OrderItems orderitems=null;
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(getQuery)){
			pstmt.setInt(1, id);
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int orderitem=res.getInt("orderitem");
				int orderid=res.getInt("orderid");
				int menuId=res.getInt("menuId");
				String itemname=res.getString("itemname");
				int Qty=res.getInt("Qty");
				int totalprice=res.getInt("totalprice");
				
				
				orderitems=new OrderItems(orderitem,orderid,menuId,itemname,Qty,totalprice);
				
				
				
				
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		return orderitems;
	}
	@Override
	public void updateorderitem(OrderItems orderitem) {
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(updateQuery)){
			pstmt.setInt(1, orderitem.getQty());
			pstmt.setDouble(2, orderitem.getTotal_price());
			pstmt.setInt(3, orderitem.getOrder_itemid());
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		

	}



	@Override
	public void deleteorderitem(int id) {
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(DeleteQuery)){
			pstmt.setInt(1, id);
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		

	}

	@Override
	public List<OrderItems> allorderitems() {
		
		List<OrderItems> allitems=new ArrayList<OrderItems>();
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(allorderitems)){
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int orderitem=res.getInt("orderitem");
				int orderid=res.getInt("orderid");
				String itemname=res.getString("itemname");
				int Qty=res.getInt("Qty");
				int totalprice=res.getInt("totalprice");
				
				
				OrderItems orderitems=new OrderItems(orderitem,orderid,totalprice, itemname,Qty,totalprice);
				allitems.add(orderitems);
			
			
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return allitems;
	}



	
	
}
