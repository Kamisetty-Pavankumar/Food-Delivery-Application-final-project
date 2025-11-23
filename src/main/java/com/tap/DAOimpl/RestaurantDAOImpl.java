package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {
	
	private static final String SELECT_QUERY="SELECT * FROM `restaurant`";

	@Override
	public void addRestaurant(Restaurant restaurant) {
		// TODO Auto-generated method stub

	}

	@Override
	public Restaurant getRestaurant(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteRestaurant(int id) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		Restaurant restaurant=null;
		List<Restaurant> list = new ArrayList<Restaurant>();
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(SELECT_QUERY);)
		{
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				
				restaurant=new Restaurant(result.getInt("restaurantID"),
						result.getString("name"),
						result.getString("address"),
						result.getDouble("rating"), 
						result.getString("cusineType"),
						result.getBoolean("isActive"),
						result.getString("eta"),
						result.getInt("adminUserId"),
						result.getString("imagepath")
						);
				list.add(restaurant);
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	
	

	@Override
	public Restaurant getRestaurantById(String restaurantId) {
	    Restaurant restaurant = null;

	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement stmt = con.prepareStatement(
	            "SELECT * FROM restaurant WHERE restaurantId = ?"
	        );
	        
	        stmt.setInt(1, Integer.parseInt(restaurantId)); // restaurantId is INT

	        ResultSet rs = stmt.executeQuery();

	        if (rs.next()) {
	            restaurant = new Restaurant(
	                rs.getInt("restaurantId"),
	                rs.getString("name"),
	                rs.getString("address"),
	                rs.getDouble("rating"),
	                rs.getString("cusineType"),
	                rs.getBoolean("isActive"),
	                rs.getString("eta"),
	                rs.getInt("adminUserId"),
	                rs.getString("imagepath")
	            );
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return restaurant;
	}
	

}
