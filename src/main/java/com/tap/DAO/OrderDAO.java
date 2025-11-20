package com.tap.DAO;

import java.util.List;

import com.tap.model.Order;

public interface OrderDAO {

	int addOrder(Order order);
	Order getOrder(int id);
	void updateOrder(Order order);
	void deleteOrder(int id);
	List<Order> getAllOrder();
}
