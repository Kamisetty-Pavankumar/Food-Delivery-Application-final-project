package com.tap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurantMenu")
public class RestaurantMenuServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));

        List<Menu> menuList = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fda_database", "root", "Pavankumar@1712");

            String sql = "SELECT * FROM menu WHERE restaurantId = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, restaurantId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Menu m = new Menu();
                m.setMenuId(rs.getInt("menuId"));
                m.setRestaurantId(rs.getInt("restaurantId"));
                m.setItemName(rs.getString("itemName"));
                m.setDescription(rs.getString("description"));
                m.setPrice(rs.getInt("price"));
                m.setRatings(rs.getDouble("ratings"));
                m.setIsAvailable(rs.getString("isAvailable"));
                m.setImagePath(rs.getString("imagePath"));

                menuList.add(m);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("menuItems", menuList);
        request.setAttribute("restaurantId", restaurantId);
        request.getRequestDispatcher("restaurant_menu.jsp").forward(request, response);
    }
}



