package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBConnection;

public class MenuDAOImpl implements MenuDAO {

	private static final String SELECT_QUERY="SELECT * FROM `menu`";
	private static final String SPECIAL_QUERY="SELECT * FROM `menu` where `restaurantId`=?";
	private static final String GET_QUERY = "SELECT * FROM `menu` WHERE `menuId`=?";
	@Override
	public void addMenu(Menu menu) {
		// TODO Auto-generated method stub

	}

	@Override
	public Menu getMenu(int id) {
		Menu menu=null;
		
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(GET_QUERY);)
		{
			
			statement.setInt(1,id);
			
		    ResultSet result = statement.executeQuery();
		    while(result.next()) {
		    	menu=new Menu(result.getInt("menuId"), 
		    			result.getInt("restaurantId"), 
		    			result.getString("itemName"), 
		    			result.getString("description"), 
		    			result.getInt("price"), 
		    			result.getDouble("ratings"), 
		    			result.getString("isAvailable"), 
		    			result.getString("imagepath"));
		    	
		    }
		 
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return menu;
	}

	@Override
	public void updateMenu(Menu menu) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteMenu(int id) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Menu> getAllMenu() {
		Menu menu=null;
		List<Menu> list = new ArrayList<Menu>();
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(SELECT_QUERY);)
		{
			
			ResultSet result = statement.executeQuery();
			while(result.next()) {
		    	menu=new Menu(result.getInt("menuId"), 
		    			result.getInt("restaurantId"), 
		    			result.getString("itemName"), 
		    			result.getString("description"), 
		    			result.getInt("price"), 
		    			result.getDouble("ratings"), 
		    			result.getString("isAvailable"), 
		    			result.getString("imagepath"));
		    	list.add(menu);
		    }
			
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}

	@Override
	public List<Menu> getALLRestaurantMenu(int id) {
		Menu menu= null;
		List<Menu> list = new ArrayList<Menu>();
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(SPECIAL_QUERY);)
		{
			statement.setInt(1,id);
			
			ResultSet result = statement.executeQuery();
			while(result.next()) {
		    	menu=new Menu(result.getInt("menuId"), 
		    			result.getInt("restaurantId"), 
		    			result.getString("itemName"), 
		    			result.getString("description"), 
		    			result.getInt("price"), 
		    			result.getDouble("ratings"), 
		    			result.getString("isAvailable"), 
		    			result.getString("imagepath"));
		    	list.add(menu);
		    }
			
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}

}
