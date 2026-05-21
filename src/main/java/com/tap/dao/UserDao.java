package com.tap.dao;

import java.util.List;

import com.tap.models.User;


public interface UserDao {
	
	
	int adduser(User user);
	User getUser(int userId);
	void updateUser(User user);
	void deleteUser(int userId);
	List<User> getAllUsers();
	
	
	

}
