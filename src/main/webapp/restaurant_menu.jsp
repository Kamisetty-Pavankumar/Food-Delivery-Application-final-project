<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.tap.model.Menu"%>
<!DOCTYPE html>
<html>
<head>
<title>Restaurant Menu</title>

<style>
body {
	font-family: Arial;
	background: #f9f9f9;
	padding: 20px;
}

table {
	width: 100%;
	border-collapse: collapse;
	background: white;
	box-shadow: 0px 4px 12px rgba(0, 0, 0, 0.1);
}

th {
	background: #FC8019;
	color: white;
	padding: 12px;
}

td {
	padding: 12px;
	border-bottom: 1px solid #ddd;
}

button {
	background: red;
	color: white;
	padding: 8px;
	border: none;
	border-radius: 6px;
}

img {
	width: 70px;
	border-radius: 6px;
}
</style>

</head>

<body>

	<h2>
		Menu for Restaurant ID:
		<%= request.getAttribute("restaurantId") %></h2>

	<a
		href="add_menu.jsp?restaurantId=<%= request.getAttribute("restaurantId") %>">
		<button style="background: #FC8019; margin-bottom: 10px;">Add
			New Item</button>
	</a>

	<table>
		<tr>
			<th>Name</th>
			<th>Description</th>
			<th>Price</th>
			<th>Rating</th>
			<th>Available</th>
			<th>Image</th>
			<th>Delete</th>
		</tr>

		<%
List<Menu> items = (List<Menu>) request.getAttribute("menuItems");
for(Menu m : items){
%>

		<tr>
			<td><%= m.getItemName() %></td>
			<td><%= m.getDescription() %></td>
			<td>₹ <%= m.getPrice() %></td>
			<td><%= m.getRatings() %></td>
			<td><%= m.getIsAvailable() %></td>
			<td><img src="<%= m.getImagePath() %>"></td>
			<td><a
				href="deleteMenu?menuId=<%= m.getMenuId() %>&restaurantId=<%= m.getRestaurantId() %>">
					<button>Delete</button>
			</a></td>
		</tr>

		<% } %>

	</table>

</body>
</html>
