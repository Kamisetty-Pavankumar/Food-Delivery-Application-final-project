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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	
	    private UserDAO userDAO;

	    @Override
	    public void init() throws ServletException {
	        userDAO = new UserDAOImpl();
	    }

	    @Override
	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        String emailOrUsername = request.getParameter("emailOrUsername");
	        String password = request.getParameter("password");

	        // Fetch user by email or username
	        User user = userDAO.getUserByEmailOrUsername(emailOrUsername);

	        if (user != null && user.getPassword().equals(password)) {
	            // ✅ Login success
	            HttpSession session = request.getSession();
	            session.setAttribute("loggedInUser", user); // store entire user object
	            session.setAttribute("userId", user.getUserid()); // optional: store just ID

	            System.out.println("✅ Login successful for: " + user.getUsername());
	            response.sendRedirect("home"); // or home page
	        } else {
	            // ❌ Login failed
	        	// ❌ Login failed
	            System.out.println("❌ Invalid credentials for: " + emailOrUsername);

	            // Send error message to JSP
	            request.setAttribute("loginError", "Invalid email or password!");

	            // Forward back to login.jsp (not redirect)
	            request.getRequestDispatcher("login.jsp").forward(request, response);
	        }
	    }
	

}
