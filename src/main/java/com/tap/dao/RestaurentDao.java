package com.tap.dao;

import java.util.List;

import com.tap.models.Restaurent;

public interface RestaurentDao {
	int addRestaurent(Restaurent rest);
	Restaurent getRestaurents(int id);
	void updateRestaurents(Restaurent rest);
	void deleteRestaurents(int id);
	List<Restaurent> allRestaurents();

}
