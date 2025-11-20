package com.tap;




import java.io.IOException;
import java.sql.SQLException;

import com.tap.DAOimpl.MenuDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Cart cart = (Cart) session.getAttribute("cart");

		//  Step 1: Handle restaurantId safely
		String restaurantIdParam = request.getParameter("restaurantId");
		Integer currentRestaurantId = (Integer) session.getAttribute("restaurantId");
		Integer newRestaurantId = null;

		if (restaurantIdParam != null && !restaurantIdParam.isEmpty()) {
			try {
				newRestaurantId = Integer.parseInt(restaurantIdParam);
			} catch (NumberFormatException e) {
				System.out.println("Invalid restaurantId: " + restaurantIdParam);
			}
		}

		//  Step 2: Initialize cart if null or restaurant changed
		if (cart == null || (newRestaurantId != null && !newRestaurantId.equals(currentRestaurantId))) {
			cart = new Cart();
			session.setAttribute("cart", cart);
			if (newRestaurantId != null) {
				session.setAttribute("restaurantId", newRestaurantId);
			}
		}

		//  Step 3: Handle actions safely
		String action = request.getParameter("action");
		try {
			if ("add".equals(action)) {
				addItemToCart(request, cart);
			} else if ("update".equals(action)) {
				updateCartItem(request, cart);
			} else if ("remove".equals(action)) {
				removeItemFromCart(request, cart);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		response.sendRedirect("cart.jsp");
	}

	//  Safely add item to cart
	private void addItemToCart(HttpServletRequest request, Cart cart)
			throws ClassNotFoundException, SQLException {

		String itemIdStr = request.getParameter("itemId");
		String quantityStr = request.getParameter("quantity");

		if (itemIdStr == null || quantityStr == null) {
			System.out.println("Missing itemId or quantity in addItemToCart");
			return;
		}

		int itemId = Integer.parseInt(itemIdStr);
		int quantity = Integer.parseInt(quantityStr);

		MenuDAOImpl menuDAO = new MenuDAOImpl();
		Menu menuItem = menuDAO.getMenu(itemId);

		if (menuItem != null) {
			CartItem item = new CartItem(
					menuItem.getMenuId(),
					menuItem.getRestaurantId(),
					menuItem.getItemName(),
					menuItem.getPrice(),
					quantity);
			cart.addItem(item);
		}
	}

	//  Safely update cart item
	private void updateCartItem(HttpServletRequest request, Cart cart) {
		String itemIdStr = request.getParameter("itemId");
		String quantityStr = request.getParameter("quantity");

		if (itemIdStr == null || quantityStr == null) {
			System.out.println("Missing itemId or quantity in updateCartItem");
			return;
		}

		try {
			int itemId = Integer.parseInt(itemIdStr);
			int quantity = Integer.parseInt(quantityStr);
			cart.updateItem(itemId, quantity);
		} catch (NumberFormatException e) {
			System.out.println("Invalid itemId or quantity format in updateCartItem");
		}
	}

	//  Safely remove item from cart
	private void removeItemFromCart(HttpServletRequest request, Cart cart) {
		String itemIdStr = request.getParameter("itemId");
		if (itemIdStr == null || itemIdStr.isEmpty()) {
			System.out.println("Missing itemId in removeItemFromCart");
			return;
		}

		try {
			int itemId = Integer.parseInt(itemIdStr);
			cart.removeItem(itemId);
		} catch (NumberFormatException e) {
			System.out.println("Invalid itemId format in removeItemFromCart");
		}
	}


}
