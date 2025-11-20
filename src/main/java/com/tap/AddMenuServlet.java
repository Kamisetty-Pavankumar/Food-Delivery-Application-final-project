package com.tap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/addMenu")
public class AddMenuServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {


        int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
        String itemName = req.getParameter("itemName");
        String description = req.getParameter("description");
        int price = Integer.parseInt(req.getParameter("price"));
        double ratings = Double.parseDouble(req.getParameter("ratings"));
        String isAvailable = req.getParameter("isAvailable");
        String imagePath = req.getParameter("imagePath");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fda_database","root","Pavankumar@1712");

            String sql = "INSERT INTO menu (restaurantId, itemName, description, price, ratings, isAvailable, imagePath) VALUES (?,?,?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            
            pst.setInt(1, restaurantId);
            pst.setString(2, itemName);
            pst.setString(3, description);
            pst.setInt(4, price);
            pst.setDouble(5, ratings);
            pst.setString(6, isAvailable);
            pst.setString(7, imagePath);

            pst.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        res.sendRedirect("restaurantMenu?restaurantId=" + restaurantId);
    }
}


