package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDao;
import com.tap.models.Menu;
import com.tap.util.MenuConnection;

public class MenuDaoimpl implements MenuDao {

	private static final String Insert_Query = "insert into menu (menu_id,Restaurent_id,name,description,price,rating,image,type,isAvailable)"+ "values(?,?,?,?,?,?,?,?,?)";
	private static final String get_Query = "select * from menu where menu_id=?";
	private static final String Delete_Query = "delete from menu where menu_id=?";
	private static final String AllQuery = "select * from menu";
	private static final String get_rest_query = "select * from menu where restaurent_id=?";
	private String update_Query="update menu set name=?,description=?,price=?,rating=?,type=?,isAvailable=? where menu_id=?";

	@Override
	public int AddMenu(Menu menu) {
		int res=0;
		try(Connection con=MenuConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Insert_Query)){
			pstmt.setInt(1, menu.getMenu_id());
			pstmt.setInt(2, menu.getRestaurent_id());
			pstmt.setString(3, menu.getName());
			pstmt.setString(4, menu.getDescription());
			pstmt.setInt(5, menu.getPrice());
			pstmt.setInt(6, menu.getRating());
			pstmt.setString(7, menu.getImage());
			pstmt.setString(8, menu.getType());
			pstmt.setBoolean(9, menu.getIsAvilable());
			res=pstmt.executeUpdate();




		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return  res;

	}




	@Override
	public Menu getMenus(int id) {
		Menu menu=null;

		try(Connection con=MenuConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(get_Query)){
			pstmt.setInt(1, id);
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int menu_id=res.getInt("menu_id");
				int Restaurent_id=res.getInt("Restaurent_id");
				String name=res.getString("name");
				String description=res.getString("description");
				int price=res.getInt("price");
				int rating=res.getInt("Rating");
				String image=res.getString("image");
				String type=res.getString("type");
				Boolean isAvailable=res.getBoolean("isAvailable");


				menu=new Menu(menu_id, Restaurent_id, name, description, price, rating, image, type, isAvailable);


			}


		}
		catch(Exception e) {
			e.printStackTrace();
		}

		return menu;
	}

	@Override
	public void UpdateMenu(Menu menu) {
		try(Connection con=MenuConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(update_Query)){
			pstmt.setString(1, menu.getName());
			pstmt.setString(2, menu.getDescription());
			pstmt.setInt(3, menu.getPrice());
			pstmt.setInt(4,menu.getRating());
			pstmt.setString(5, menu.getType());
			pstmt.setBoolean(6, menu.getIsAvilable());
			pstmt.setInt(7, menu.getMenu_id());
			int res=pstmt.executeUpdate();
			System.out.println(res);






		}
		catch(Exception e) {
			e.printStackTrace();
		}



	}

	@Override
	public void DeleteMenu(int id) {
		try(Connection con=MenuConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Delete_Query)){
			pstmt.setInt(1, id);
			int res=pstmt.executeUpdate();
			System.out.println(res);

		}
		catch(Exception e) {
			e.printStackTrace();
		}


	}

	@Override
	public List<Menu> allMenu() {
		List<Menu> allitms=new ArrayList<Menu>();

		try(Connection con=MenuConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(AllQuery)){
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int menu_id=res.getInt("menu_id");
				int Restaurent_id=res.getInt("Restaurent_id");
				String name=res.getString("name");
				String description=res.getString("description");
				int price=res.getInt("price");
				int rating=res.getInt("rating");
				String image=res.getString("image");
				String type=res.getString("type");
				Boolean isAvailable=res.getBoolean("isAvailable");


				Menu menu=new Menu(menu_id, Restaurent_id, name, description, price, rating, image, type, isAvailable);
				allitms.add(menu);


			}



		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return allitms;


	}




	@Override
	public List<Menu> getMenuByRestid(int id) {
		List<Menu> allitms=new ArrayList<Menu>();

		try(Connection con=MenuConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(get_rest_query)){
			pstmt.setInt(1, id);

			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int menu_id=res.getInt("menu_id");
				int Restaurent_id=res.getInt("Restaurent_id");
				String name=res.getString("name");
				String description=res.getString("description");
				int price=res.getInt("price");
				int rating=res.getInt("rating");
				String image=res.getString("image");
				String type=res.getString("type");
				Boolean isAvailable=res.getBoolean("isAvailable");


				Menu menu=new Menu(menu_id, Restaurent_id, name, description, price, rating, image, type, isAvailable);
				allitms.add(menu);


			}



		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return allitms;




	}
}