package com.tap.DAO;

import java.util.List;

import com.tap.model.OrderItem;

public interface OrderItemDAO {

	void addOrderItem(OrderItem orderitem);
	OrderItem getOrderItem(int id);
	void updateOrder(OrderItem orderitem);
	void deleteOrderItem(int id);
	List<OrderItem> getAllOrderItem();
}
