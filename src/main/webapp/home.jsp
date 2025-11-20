<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page
	import="java.util.List,com.tap.model.Restaurant,com.tap.model.User"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Restaurant Listings</title>
<style>
/* ---------------- GLOBAL ---------------- */
body {
    font-family: 'Poppins', Arial, sans-serif;
    margin: 0;
    padding: 0;
    background-color: #fafafa;
}

/* ---------------- HEADER ---------------- */
.header {
    background-color: white;
    padding: 15px 40px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    box-shadow: 0 2px 8px rgba(0,0,0,0.08);
    position: sticky;
    top: 0;
    z-index: 100;
}

.header h1 {
    margin: 0;
    font-size: 26px;
    font-weight: 700;
    color: #ff6600;
}

.header nav a {
    color: #333;
    text-decoration: none;
    margin-left: 25px;
    font-weight: 600;
    transition: 0.2s ease;
}

.header nav a:hover {
    color: #ff6600;
}

/* ---------------- HERO BANNER ---------------- */
.hero {
    width: 100%;
    height: 320px;
    background: url('banner-orange.jpg');
    background-size: cover;
    background-position: center;
    border-radius: 0;
    display: flex;
    align-items: center;
    padding-left: 60px;
}

.hero h2 {
    color: white;
    font-size: 48px;
    font-weight: 700;
    text-shadow: 0 3px 10px rgba(0,0,0,0.4);
}

/* ---------------- RESTAURANT GRID ---------------- */
.container {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
    gap: 25px;
    padding: 40px;
}

/* ---------------- RESTAURANT CARD ---------------- */
.card {
    background-color: white;
    border-radius: 18px;
    box-shadow: 0 4px 18px rgba(0,0,0,0.08);
    overflow: hidden;
    transition: 0.25s ease;
}

.card:hover {
    transform: translateY(-6px);
    box-shadow: 0 10px 26px rgba(0,0,0,0.12);
}

.card img {
    width: 100%;
    height: 180px;
    object-fit: cover;
}

.card-content {
    padding: 18px;
}

.card h3 {
    margin: 0;
    font-size: 20px;
    font-weight: 700;
}

.rating {
    color: #ffb400;
    margin: 8px 0;
    font-weight: 600;
}

.address {
    font-size: 14px;
    color: #777;
}

.description {
    font-size: 14px;
    color: #444;
    margin-top: 10px;
}

.eta {
    background-color: #ff6600;
    color: white;
    padding: 6px 12px;
    border-radius: 8px;
    font-size: 13px;
    font-weight: 600;
    display: inline-block;
    margin-top: 10px;
}

/* ---------------- LINK RESET ---------------- */
.anchartagrestaurant {
    text-decoration: none;
    color: inherit;
}




.sub-heading {
	margin-top: 10px;
	background-color: #ff6600;
	color: white;
	padding: 20px;
	text-align: center;
	font-size: 28px;
	font-weight: bold;
	letter-spacing: 1px;
}

footer {
	text-align: center;
	background-color: #333;
	color: #fff;
	padding: 15px;
	font-size: 14px;
}
.header nav span {
  color: #333;
  font-weight: bold;
}

.anchartagrestaurant {
	text-decoration: none;
}
.hero {
    width: 100%;
    height: 330px;
    background-image: url('imgaes/banner2.png'); /* your generated banner */
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    margin-top: 0;
}

</style>
</head>
<body>

	<%
    User loggedInUser = (User) session.getAttribute("loggedInUser");
%>
	<header class="header">
		<h1>FoodieZone</h1>
		<nav>
			<a href="home">Home</a> <a href="myorders">My Orders</a> <a
				href="cart.jsp">Cart</a>

			<% if (loggedInUser != null) { %>
			<!--  If user is logged in -->
			<span style="margin-left: 20px; font-weight: bold;">Welcome, <%= loggedInUser.getUsername() %>!
			</span> <a href="logout" style="margin-left: 15px;">Logout</a>
			<% } else { %>
			<!--  If user is NOT logged in -->
			<a href="login.html">Login</a> <a href="signup.html">Sign Up</a>
			<% } %>
		</nav>
	</header>

     <div class="hero"></div>

	<h1 class="sub-heading">Top Restaurants Near You</h1>

	<div class="container">

		<% List<Restaurant> allRestaurants = (List<Restaurant>)request.getAttribute("allRestaurants");
  
  
  for (Restaurant restaurant : allRestaurants) {
	  %>
		<a class="anchartagrestaurant"
			href="menu?restaurantId=<%= restaurant.getRestaurantId()%>">
			<div class="card">
				<img src="<%= restaurant.getImagepath() %>" alt="Restaurant 1">
				<div class="card-content">
					<h3><%= restaurant.getName() %></h3>
					<div class="rating"><%= restaurant.getRating() %></div>
					<div class="address"><%= restaurant.getAddress() %></div>
					<div class="description"><%= restaurant.getCusineType() %></div>
					<span class="eta"><%= restaurant.getEta() %></span>
				</div>
			</div>
		</a>
		<% 
	}
  %>




	</div>



</body>
</html>

