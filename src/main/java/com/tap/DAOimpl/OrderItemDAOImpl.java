package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import com.tap.DAO.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

	private static final String INSERT_QUERY="insert into orderitem(orderId, menuId, quantity, totalPrice) values(?,?,?,?)";

	@Override
	public void addOrderItem(OrderItem orderitem) {
		try (Connection connection = DBConnection.getConnection();
				 PreparedStatement statement = connection.prepareStatement(INSERT_QUERY);)
		{
			
			
		
			 statement.setInt(1, orderitem.getOrderId());
			 statement.setInt(2,orderitem.getMenuId());
			 statement.setInt(3,orderitem.getQuantity());
			 statement.setDouble(4, orderitem.getTotalPrice());
			
			 
			 
			 int executeUpdate = statement.executeUpdate();
			 System.out.println(executeUpdate);
			 	
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public OrderItem getOrderItem(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateOrder(OrderItem orderitem) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteOrderItem(int id) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<OrderItem> getAllOrderItem() {
		// TODO Auto-generated method stub
		return null;
	}

}
