package com.tap;

import java.io.IOException;

import com.tap.DAO.RestaurantDAO;
import com.tap.DAOimpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/restaurantLogin")
public class RestaurantLoginServlet extends HttpServlet {

    private RestaurantDAO restaurantDAO;

    @Override
    public void init() throws ServletException {
        restaurantDAO = new RestaurantDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String restaurantId = request.getParameter("restaurantId");
        int adminUserId = Integer.parseInt(request.getParameter("adminUserId"));

        // Fetch restaurant by ID
        Restaurant restaurant = restaurantDAO.getRestaurantById(restaurantId);

        if (restaurant != null && restaurant.getAdminUserId() == adminUserId) {

            HttpSession session = request.getSession();

            // ⭐ Store all required session details
            session.setAttribute("restaurantId", restaurant.getRestaurantId());
            session.setAttribute("restaurantName", restaurant.getName());  // NAME FIXED
            session.setAttribute("adminUserId", restaurant.getAdminUserId()); // ADMIN ID FIXED

            // Debug log (helps you verify)
            System.out.println("Login OK => ID=" + restaurant.getRestaurantId() +
                               ", Name=" + restaurant.getName() +
                               ", AdminUserId=" + restaurant.getAdminUserId());

            // Redirect to dashboard
            response.sendRedirect("restaurantview.jsp");

        } else {

            System.out.println("Restaurant login failed!");

            request.setAttribute("restaurantError", "Invalid Restaurant ID or Admin User ID!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
