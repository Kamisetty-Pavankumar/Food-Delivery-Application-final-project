package com.tap;

import java.io.IOException;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.DAOimpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	RestaurantDAO impl = new RestaurantDAOImpl();
	List<Restaurant> allRestaurants = impl.getAllRestaurant();

	for (Restaurant restaurant : allRestaurants) {
		System.out.println(restaurant);
	}
	req.setAttribute("allRestaurants", allRestaurants);
	RequestDispatcher rd = req.getRequestDispatcher("home.jsp");
	rd.forward(req, resp);
		
		
	}

}
