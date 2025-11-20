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

@WebServlet("/deleteMenu")
public class DeletemenuServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int menuId = Integer.parseInt(req.getParameter("menuId"));
        int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fda_database", "root", "Pavankumar@1712");

            String sql = "DELETE FROM menu WHERE menuId=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, menuId);
            pst.executeUpdate();

            con.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        res.sendRedirect("restaurantMenu?restaurantId=" + restaurantId);
    }
}

