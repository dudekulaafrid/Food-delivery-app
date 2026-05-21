package com.tap.daoimpl;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.Ordersdao;
import com.tap.models.Orders;
import com.tap.util.RestConnection;

public class OdersDaoImpl implements Ordersdao {

	private static final String addQuery = "insert into orders(order_id, user_id, restaurent_id, total_amout, orer_date, payment_method, status)"
			+"values(?,?,?,?,?,?,?)";
	private static final String getQuery = "select * from orders where order_id=?";
	private static final String updateQuery = "update  orders set total_amout=?,address=?,payment_method=?  where order_id=?";
	private static final String deleteQuery = "delete from orders where order_id=?";
	private static final String allOrders = "select * from orders";

	@Override
	public int addOrders(Orders order) {
		int orderId=0;
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(addQuery,Statement.RETURN_GENERATED_KEYS)){
			pstmt.setInt(1, order.getUser_id());
			pstmt.setInt(2, order.getRestaurent_id());
			pstmt.setDouble(3, order.getTotal_amount());
			pstmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
			pstmt.setString(5, order.getPayment_method());
			pstmt.setString(6, order.getStatus());
			int affectedRows=pstmt.executeUpdate();
			if(affectedRows==0) {
				throw new SQLException("Creating order failed ,no Row affected");
				
			}
			try(ResultSet generatedKeys=pstmt.getGeneratedKeys()){
				if(generatedKeys.next()) {
					orderId=generatedKeys.getInt(1);
					
					
				}
				else {
					throw new SQLException("Creating Order Failed,no id obtained");
					
				}
				
			}



		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return orderId;




	}

	@Override
	public Orders getorders(int id) {
		Orders order=null;
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(getQuery)){
			pstmt.setInt(1, id);
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int order_id=res.getInt("order_id");
				int user_id=res.getInt("user_id");
				int restaurent_id=res.getInt("restaurent_id");
				int total_amout=res.getInt("total_amout");
				Timestamp orer_date=res.getTimestamp("orer_date");
				String address=res.getString("address");
				String payment_method=res.getString("payment_method");
				String status=res.getString("status");


				order=new Orders(order_id, user_id, restaurent_id, total_amout, address, payment_method, status);
			}


		}
		catch(Exception e) {
			e.printStackTrace();
		}




		return order;
	}

	@Override
	public void updateOrder(Orders order) {
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(updateQuery)){
			pstmt.setDouble(1, order.getTotal_amount());
			pstmt.setString(2, order.getAddress());
			pstmt.setString(3, order.getPayment_method());
			pstmt.setInt(4, order.getOrder_id());

			int res=pstmt.executeUpdate();
			System.out.println(res);


		}
		catch(Exception e) {
			e.printStackTrace();
		}



	}

	@Override
	public void deleteOrder(int id) {
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(deleteQuery)){
			pstmt.setInt(1, id);
			int res=pstmt.executeUpdate();
			System.out.println(res);


		}
		catch(Exception e) {
			e.printStackTrace();
		}


	}

	@Override
	public List<Orders> getAllOrders() {
		List<Orders> listoforders=new ArrayList<>();
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(allOrders)){
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int order_id=res.getInt("order_id");
				int user_id=res.getInt("user_id");
				int restaurent_id=res.getInt("restaurent_id");
				int total_amout=res.getInt("total_amout");
				Timestamp orer_date=res.getTimestamp("orer_date");
				String address=res.getString("address");
				String payment_method=res.getString("payment_method");
				String status=res.getString("status");


				Orders order=new Orders(order_id, user_id, restaurent_id, total_amout,orer_date, address, payment_method, status);
				listoforders.add(order);



			}



		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return listoforders;

	}
}
