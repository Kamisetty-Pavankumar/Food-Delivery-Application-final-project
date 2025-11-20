package com.tap.DAO;

import java.util.List;

import com.tap.model.Menu;


public interface MenuDAO {
	void addMenu(Menu menu);
	Menu getMenu(int id);
	void updateMenu(Menu menu);
	void deleteMenu(int id);
	List<Menu> getAllMenu();
	List<Menu> getALLRestaurantMenu(int id);
}
