package com.tap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurantLogin")
public class RestaurantLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        int adminUserId = Integer.parseInt(request.getParameter("adminUserId"));

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/foodiezone", "root", "yourpassword");

            String query = "SELECT * FROM restaurant WHERE restaurantId = ? AND adminUserId = ?";
            ps = con.prepareStatement(query);

            ps.setInt(1, restaurantId);
            ps.setInt(2, adminUserId);

            rs = ps.executeQuery();

            if (rs.next()) {
                // SUCCESS — redirect to restaurant dashboard
                response.sendRedirect("restaurantDashboard.jsp");
            } else {
                // INVALID — show error
                request.setAttribute("error", "Invalid Restaurant ID or Admin User ID");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

