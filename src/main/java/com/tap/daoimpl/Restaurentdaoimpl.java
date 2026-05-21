package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurentDao;
import com.tap.models.Restaurent;
import com.tap.util.RestConnection;

public class Restaurentdaoimpl implements RestaurentDao {
	private static final String AddRestaurents ="insert into restaurent (restaurent_id,restaurentname,admin_id,address,cuisine,rating,Eta,imageurl,isAvilable)"
			+"values(?,?,?,?,?,?,?,?,?)";
	private static final String Get_Rest_BtId = "select * from restaurent where restaurent_id=? ";
	private static final String UpDate_Query = "update restaurent set restaurentname=?,address=?,cuisine=?,rating=?,Eta=?,imageurl=?,isAvilable=? where restaurent_id=?";
	private static final String Delete_Query = "delete from restaurent where restaurent_id=?";
	private static final String Get_allRest = "select * from restaurent";







	@Override
	public int addRestaurent(Restaurent rest) {
		int res=0;
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(AddRestaurents)){


			pstmt.setInt(1, rest.getRestaurantId());
			pstmt.setString(2, rest.getName());
			pstmt.setInt(3, rest.getAdminId());
			pstmt.setString(4, rest.getAddress());
			pstmt.setString(5, rest.getCuisine());
			pstmt.setInt(6, rest.getRating());
			pstmt.setObject(7, rest.getEta());
			pstmt.setString(8, rest.getImage_url());
			pstmt.setBoolean(9, rest.getIsAvailable());


			res=pstmt.executeUpdate();



		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return res;



	}

	@Override
	public Restaurent getRestaurents(int id) {
		Restaurent rest=null;
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Get_Rest_BtId)){
			pstmt.setInt(1, id);
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int restaurent_id=res.getInt("restaurent_id");
				String restaurentname=res.getString("restaurentname");
				int admin_id=res.getInt("admin_id");
				String address=res.getString("address");
				String cuisine=res.getString("cuisine");
				int rating=res.getInt("rating");
				LocalDateTime Eta = res.getTimestamp("Eta").toLocalDateTime();

				String image_url=res.getString("imageurl");
				Boolean isAvilable=res.getBoolean("isAvilable");


				rest=new Restaurent(id, restaurentname, admin_id, address, cuisine, rating, Eta,image_url,  isAvilable);



			}






		}
		catch (Exception e) {
			e.printStackTrace();
		}






		return rest;






	}

	@Override
	public void updateRestaurents(Restaurent rest) {
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(UpDate_Query)) {


			pstmt.setString(1,rest.getName());
			pstmt.setString(2, rest.getAddress());
			pstmt.setString(3, rest.getCuisine());
			pstmt.setInt(4, rest.getRating());
			pstmt.setObject(5, rest.getEta());
			pstmt.setString(6, rest.getImage_url());
			pstmt.setBoolean(7, rest.getIsAvailable());
			pstmt.setInt(8, rest.getRestaurantId());


			int res=pstmt.executeUpdate();
			System.out.println(res);


		}
		catch(Exception e) {
			e.printStackTrace();

		}
	}




	@Override
	public void deleteRestaurents(int Restaurentid) {

		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Delete_Query)){

			pstmt.setInt(1, Restaurentid);
			int res=pstmt.executeUpdate();
			System.out.println(res);




		}
		catch(Exception e) {
			e.printStackTrace();

		}

	}



	@Override
	public List<Restaurent> allRestaurents() {
		List<Restaurent> listofrest=new ArrayList<Restaurent>();
		try(Connection con=RestConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Get_allRest)) {
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int restaurent_id=res.getInt("restaurent_id");
				String restaurentname=res.getString("restaurentname");
				int admin_id=res.getInt("admin_id");
				String address=res.getString("address");
				String cuisine=res.getString("cuisine");
				int rating=res.getInt("rating");
				LocalDateTime Eta = res.getTimestamp("Eta").toLocalDateTime();
				String image_url=res.getString("imageurl");

				Boolean isAvilable=res.getBoolean("isAvilable");


				Restaurent rest=new Restaurent(restaurent_id, restaurentname, admin_id, address, cuisine, rating, Eta,image_url,  isAvilable);

				listofrest.add(rest);
			}




		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return listofrest;

	}
	





}
