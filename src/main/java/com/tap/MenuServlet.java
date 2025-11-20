package com.tap;

import java.io.IOException;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.DAOimpl.MenuDAOImpl;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		MenuDAO impl = new MenuDAOImpl();
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		List<Menu> allRestaurantMenu = impl.getALLRestaurantMenu(restaurantId);
		
		for (Menu menu : allRestaurantMenu) {
			System.out.println(menu);
		}
		
		req.setAttribute("allRestaurantMenu", allRestaurantMenu);
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
	}
}
