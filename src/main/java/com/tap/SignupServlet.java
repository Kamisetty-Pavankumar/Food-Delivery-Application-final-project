package com.tap;

import java.io.IOException;

import com.tap.DAO.UserDAO;
import com.tap.DAOimpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name = request.getParameter("name");
		String username = request.getParameter("username");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String phone = request.getParameter("phone");
		String address = request.getParameter("address");
	

		
		
		
		UserDAO obj = new UserDAOImpl();
		User user = new User(name, username, password, email, phone, address, "customer", null, null);
		obj.addUser(user);
		
		response.sendRedirect("login.html");
	}
}
