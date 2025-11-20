package com.tap;


import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.model.Order;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/myorders")
public class MyOrdersServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Integer userId = (Integer) session.getAttribute("userId");

		if (userId == null) {
			response.sendRedirect("login.html");
			return;
		}


		List<Order> orders = new ArrayList<>();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/fda_database", "root", "Pavankumar@1712"
					);

			String sql = "SELECT * FROM orders WHERE userId = ? ORDER BY orderDate DESC";
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setInt(1, userId);

			ResultSet rs = pst.executeQuery();

			while (rs.next()) {
				Order order = new Order();
				order.setOrderId(rs.getInt("orderId"));
				order.setUserId(rs.getInt("userId"));
				order.setRestaurantId(rs.getInt("restaurantId"));
				order.setOrderdate(rs.getTimestamp("orderdate"));
				order.setTotalAmount(rs.getDouble("totalAmount"));
				order.setStatus(rs.getString("status"));
				order.setPaymentMode(rs.getString("paymentMode"));

				orders.add(order);
			}

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

		request.setAttribute("orders", orders);
		RequestDispatcher rd = request.getRequestDispatcher("myorders.jsp");
		rd.forward(request, response);
	}


}
