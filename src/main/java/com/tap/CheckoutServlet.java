
package com.tap;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;

import com.tap.DAO.OrderDAO;
import com.tap.DAOimpl.OrderDAOImpl;
import com.tap.DAOimpl.OrderItemDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet{
 
	private OrderDAO orderDAO;
	private OrderItemDAOImpl orderItemDAOImpl;
	
	@Override
	public void init() throws ServletException {
	    orderDAO = new OrderDAOImpl();
	    orderItemDAOImpl = new OrderItemDAOImpl();
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.html");
            return;
        }

		Cart cart = (Cart) session.getAttribute("cart");
		User user = (User) session.getAttribute("loggedInUser");
		
		if(cart != null &&  !cart.getItems().isEmpty()) {
			
			String paymentMethod = request.getParameter("paymentMethod");
			System.out.println(request.getParameter("paymentMethod"));
			String address = request.getParameter("address");
			
			
			Order order = new Order();
			
			order.setUserId(user.getUserid());
			order.setRestaurantId((int) session.getAttribute("restaurantId"));
			order.setOrderdate(new Timestamp(System.currentTimeMillis()));
			double totalAmount=0;
			for(CartItem item:cart.getItems().values()) {
				totalAmount += item.getPrice()*item.getQuantity();
			}
			order.setTotalAmount(totalAmount);
			order.setStatus("Confirmed");
			order.setPaymentMode(paymentMethod);
			
			
			
			
			
			
            int orderId = orderDAO.addOrder(order);
            
            
            for(CartItem item : cart.getItems().values()) {
            	
            	 
            	    int itemId=item.getItemId();
            	    double price=item.getPrice();
            	    int quantity = item.getQuantity();
            	    double totalPrice=price*quantity;
            	    
            	    
            	    OrderItem orderItem = new OrderItem(orderId, itemId, quantity, totalPrice);
            	 
            	    orderItemDAOImpl.addOrderItem(orderItem);
            }
            
            
            
            
            
            
            session.removeAttribute("cart");
            session.setAttribute("order", order);
            response.sendRedirect("order_confirmation.jsp");
			
		}
		else {
			response.sendRedirect("cart.jsp");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}