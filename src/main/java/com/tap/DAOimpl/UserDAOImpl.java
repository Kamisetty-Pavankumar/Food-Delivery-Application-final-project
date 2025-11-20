package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.tap.DAO.UserDAO;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class UserDAOImpl implements UserDAO {


	//private static final String INSERT_QUERY="insert into user(userid, name, username, password, email, phone, address, role, createdDate, lastLoginDate) values(?,?,?,?,?,?,?,?,?,?)";
	private static final String INSERT_QUERY = "INSERT INTO user (name, username, password, email, phone, address, role, createdDate, lastLoginDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	private static final String GET_QUERY = "SELECT * FROM `user` WHERE `userid`=?";
	private static final String UPDATE_QUERY="UPDATE `user` SET userid=?, name=?, username=?, password=?, email=?, phone=?, address=?  WHERE userid=?";
	private static final String DELETE_QUERY="DELETE from `user` WHERE userid=?";
	private static final String SELECT_QUERY="SELECT * FROM `user`";

	@Override
	public void addUser(User user) {


//		int generatedId = 7;
//
//		try (Connection connection = DBConnection.getConnection();
//				// ✅ Ask JDBC to return generated keys
//				PreparedStatement statement = connection.prepareStatement(INSERT_QUERY, PreparedStatement.RETURN_GENERATED_KEYS)) {
//
//			statement.setString(1, user.getName());
//			statement.setString(2, user.getUsername());
//			statement.setString(3, user.getPassword());
//			statement.setString(4, user.getEmail());
//			statement.setString(5, user.getPhone());
//			statement.setString(6, user.getAddress());
//			statement.setString(7, user.getRole());
//			statement.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
//			statement.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
//
//			// Execute update
//			int rowsAffected = statement.executeUpdate();
//
//			// ✅ Fetch the auto-generated userId
//			if (rowsAffected > 0) {
//				try (ResultSet rs = statement.getGeneratedKeys()) {
//					if (rs.next()) {
//						generatedId = rs.getInt(1);
//						System.out.println("✅ New user created with ID: " + generatedId);
//					}
//				}
//			}
//
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//
//		return generatedId;


				try (Connection connection = DBConnection.getConnection();
						 PreparedStatement statement = connection.prepareStatement(INSERT_QUERY);)
				{
					
					
					 statement.setString(1, user.getName());
					 statement.setString(2,user.getUsername());
					 statement.setString(3,user.getPassword());
					 statement.setString(4, user.getEmail());
					 statement.setString(5, user.getPhone());
					 statement.setString(6, user.getAddress());
					 statement.setString(7, user.getRole());
					 statement.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
					 statement.setTimestamp(9,new Timestamp(System.currentTimeMillis()));
					 
					 int executeUpdate = statement.executeUpdate();
					 System.out.println(executeUpdate);
					 	
					
				} catch (SQLException e) {
					e.printStackTrace();
				}

	}



	@Override
	public User getUser(int id) {

		User user=null;
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(GET_QUERY);)
		{	
			statement.setInt(1,id);

			ResultSet result = statement.executeQuery();
			while(result.next()) {
				user=new User(result.getInt("userid")
						,result.getString("name")
						,result.getString("username")
						,result.getString("password")
						,result.getString("email")
						,result.getString("phone")
						,result.getString("address")
						,result.getString("role")
						,result.getTimestamp("createdDate")
						,result.getTimestamp("lastLoginDate")
						);
			}


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return user;
	}

	@Override
	public void updateUser(User user) {
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(UPDATE_QUERY);)
		{


			statement.setInt(1,user.getUserid());
			statement.setString(2, user.getName());
			statement.setString(3, user.getUsername());
			statement.setString(4, user.getPassword());
			statement.setString(5, user.getEmail());
			statement.setString(6, user.getPhone());
			statement.setString(7, user.getAddress());
			statement.setInt(8,user.getUserid());


			int res = statement.executeUpdate();
			System.out.println(res);


		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void deleteUser(int id) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(DELETE_QUERY);)
		{
			statement.setInt(1, id);

			int res = statement.executeUpdate();
			System.out.print(res);



		} catch (SQLException e) {
			e.printStackTrace();
		}


	}

	@Override
	public List<User> getAllUser() {
		User user=null;
		List<User> list = new ArrayList<User>();
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(SELECT_QUERY);)
		{
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				user=new User(result.getInt("userid")
						,result.getString("name")
						,result.getString("username")
						,result.getString("password")
						,result.getString("email")
						,result.getString("phone")
						,result.getString("address")
						,result.getString("role")
						,result.getTimestamp("createdDate")
						,result.getTimestamp("lastLoginDate")
						);
				list.add(user);
			}



		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}
	
	@Override
	public User getUserByEmailOrUsername(String emailOrUsername) {
	    User user = null;
	    String query = "SELECT * FROM user WHERE email = ? OR username = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setString(1, emailOrUsername);
	        ps.setString(2, emailOrUsername);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                user = new User(
	                        rs.getInt("userid"),
	                        rs.getString("name"),
	                        rs.getString("username"),
	                        rs.getString("password"),
	                        rs.getString("email"),
	                        rs.getString("phone"),
	                        rs.getString("address"),
	                        rs.getString("role"),
	                        rs.getTimestamp("createdDate"),
	                        rs.getTimestamp("lastLoginDate")
	                );
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return user;
	}


}
