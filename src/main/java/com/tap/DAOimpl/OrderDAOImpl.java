package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;

import com.tap.DAO.OrderDAO;
import com.tap.model.Order;
import com.tap.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

	private static final String INSERT_QUERY="insert into orders(UserId, restaurantId, orderDate, totalAmount, status, paymentMode) values(?,?,?,?,?,?)";
	@Override
	public int addOrder(Order order) {

		int orderId = 0;
		try (Connection connection = DBConnection.getConnection();
				 PreparedStatement statement = connection.prepareStatement(INSERT_QUERY,Statement.RETURN_GENERATED_KEYS))
		{
			
			
			 statement.setInt(1, order.getUserId());
			 statement.setInt(2, order.getRestaurantId());
			 statement.setTimestamp(3,order.getOrderdate());
			 statement.setDouble(4,order.getTotalAmount());
			 statement.setString(5, order.getStatus());
			 statement.setString(6, order.getPaymentMode());
			
			
			 
			 int executeUpdate = statement.executeUpdate();
			// System.out.println(executeUpdate);
			 
			 ResultSet res = statement.getGeneratedKeys();
			 while(res.next()) {
				 orderId = res.getInt(1);
			 }
			 	
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return orderId;

	}

	@Override
	public Order getOrder(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrder(Order order) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteOrder(int id) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Order> getAllOrder() {
		// TODO Auto-generated method stub
		return null;
	}

}
