package com.tap.dao;

import java.util.List;

import com.tap.models.Menu;

public interface MenuDao {
	 int AddMenu(Menu menu);
	 Menu getMenus(int id);
	 List<Menu> getMenuByRestid(int id);
	 void UpdateMenu(Menu menu);
	 void DeleteMenu(int id);
	 
	 List<Menu>allMenu();
	 

}
