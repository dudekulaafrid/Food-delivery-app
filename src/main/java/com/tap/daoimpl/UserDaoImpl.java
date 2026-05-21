package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDao;
import com.tap.models.User;
import com.tap.util.Dbconnection;

public class UserDaoImpl implements UserDao {


	private static final String Inser_Query = "insert into user (userid,username,password,email,address,phonenumber,role,lastLoginDate,createdDate)"
	+"values(?,?,?,?,?,?,?,?,?)";
	private static final String Get_User_Byid =" select * from user where userid=?";
	private static final String Update_user = "update user set username=?,password=?,email=?,address=?,phonenumber=?"
			+"where userid=?";
	private static final String Delete_user = "delete from user where userid=?";
	private static final String Get_All_Users = "select * from user";
	

	@Override
	public int adduser(User user)  {
		int res=0;
		try(Connection con=Dbconnection.getConnection();
			PreparedStatement pstmt=con.prepareStatement(Inser_Query);) {
			pstmt.setInt(1, user.getUserId());
			pstmt.setString(2, user.getUserName());
			pstmt.setString(3, user.getPassword());
			pstmt.setString(4,user.getEmail());
			pstmt.setString(5, user.getAddress());
			pstmt.setString(6, user.getPhoneNumber());
			pstmt.setString(7,user.getRole());
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			res=pstmt.executeUpdate();
			
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		

	}

	@Override
	public User getUser(int userId) {
		User user=null;
		
		try(Connection con=Dbconnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Get_User_Byid);) {
		
			pstmt.setInt(1, userId);
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int userid=res.getInt("userId");
				String username=res.getString("username");
				String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String phonenumber=res.getString("phonenumber");
				String role=res.getString("role");
				Timestamp createdDate=res.getTimestamp("createdDate");
				Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");
				
				
				user=new User(userid,username,password,email,address,phonenumber,role,createdDate,lastLoginDate);	
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return user;
		
		
		
		

	}

	@Override
	public void updateUser(User user) {
		
		
		try(Connection con=Dbconnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Update_user)){
			pstmt.setString(1,user.getUserName());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5, user.getPhoneNumber());
			pstmt.setInt(6, user.getUserId());
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
	

	@Override
	public void deleteUser(int userId) {
		try(Connection con=Dbconnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Delete_user)){
			pstmt.setInt(1, userId);
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}

	@Override
	public List<User> getAllUsers() {
		List<User> ListOfUsers=new ArrayList<User>();
	
		
		try(Connection con=Dbconnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Get_All_Users)){
		ResultSet res=pstmt.executeQuery();
		while(res.next()) {
			int userid=res.getInt("userId");
			String username=res.getString("username");
			String password=res.getString("password");
			String email=res.getString("email");
			String address=res.getString("address");
			String phonenumber=res.getString("phonenumber");
			String role=res.getString("role");
			Timestamp createdDate=res.getTimestamp("createdDate");
			Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");
			User user=new User(userid,username,password,email,address,phonenumber,role,createdDate,lastLoginDate);
			ListOfUsers.add(user);
		
			
			
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return ListOfUsers;
	
	}
	
	
	
	

}
