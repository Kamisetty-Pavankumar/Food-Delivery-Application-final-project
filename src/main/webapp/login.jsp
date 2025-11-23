<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>FoodieZone Login</title>
<style>
/* YOUR SAME CSS */
body {
	margin: 0;
	font-family: 'Poppins', sans-serif;
	display: flex;
	height: 100vh;
}

.left-section {
	flex: 1;
	background-color: #ffffff;
	display: flex;
	flex-direction: column;
	justify-content: center;
	align-items: center;
	padding: 40px;
	box-shadow: 2px 0 10px rgba(0, 0, 0, 0.1);
}

.login-container {
	width: 100%;
	max-width: 400px;
}

h1 {
	color: #ff6600;
	text-align: center;
	margin-bottom: 20px;
	font-size: 28px;
}

label {
	display: block;
	margin: 10px 0 5px;
	color: #333;
	font-weight: 500;
}

input[type="text"], input[type="number"],input[type="password"] {
	width: 100%;
	padding: 12px;
	border: 1px solid #ccc;
	border-radius: 6px;
	font-size: 14px;
	transition: 0.3s;
}

input:focus {
	border-color: #ff6600;
	box-shadow: 0 0 5px rgba(255, 102, 0, 0.4);
	outline: none;
}

button {
	width: 100%;
	padding: 12px;
	margin-top: 15px;
	background-color: #ff6600;
	border: none;
	border-radius: 6px;
	color: white;
	font-size: 16px;
	font-weight: 600;
	cursor: pointer;
	transition: 0.3s;
}

button:hover {
	background-color: #e65c00;
	transform: scale(1.02);
}

.signup-text {
	text-align: center;
	margin-top: 20px;
	font-size: 14px;
}

.signup-text a {
	color: #ff6600;
	text-decoration: none;
	font-weight: 500;
}

.signup-text a:hover {
	text-decoration: underline;
}

.right-section {
	flex: 1;
	background: linear-gradient(135deg, #ff6600, #ff8533);
	color: white;
	display: flex;
	justify-content: center;
	align-items: center;
	text-align: center;
	padding: 60px;
}

.quote {
	font-size: 26px;
	font-weight: 500;
	font-style: italic;
	max-width: 500px;
}

.radio-group {
	text-align: center;
	margin-bottom: 20px;
	font-size: 16px;
	display: flex;
	justify-content: center;
	align-items: center;
	gap: 25px;
}

.radio-title {
	text-align: center;
	font-weight: 600;
	font-size: 18px;
	margin-bottom: 10px;
	color: #333;
}

@media (max-width: 768px) {
	body {
		flex-direction: column;
	}
}
</style>

<script>
function showForm() {
	let isCustomer = document.getElementById("customer").checked;

	document.getElementById("customerBox").style.display = isCustomer ? "block" : "none";
	document.getElementById("restaurantBox").style.display = isCustomer ? "none" : "block";
}

window.onload = function() {
	showForm();
}
</script>

</head>
<body>

	<div class="left-section">
		<div class="login-container">
			<h1>FoodieZone Login</h1>

			<!-- Radio Buttons -->
			<div class="radio-title">Login Type</div>

			<div class="radio-group">
				<label><input type="radio" name="loginType" id="customer" checked onclick="showForm()"> Customer</label>
				<label><input type="radio" name="loginType" id="restaurant" onclick="showForm()"> Restaurant</label>
			</div>

			<!-- CUSTOMER LOGIN FORM -->
			<form action="login" method="post" id="customerBox">
				<label>Email Or Username</label>
				<input type="text" name="emailOrUsername" placeholder="Enter your Email or Username" required> 

				<label>Password</label>
				<input type="password" name="password" placeholder="Enter your Password" required>

				<!-- ERROR MESSAGE BELOW PASSWORD -->
				<%
				    String loginError = (String) request.getAttribute("loginError");
				    if (loginError != null) {
				%>
					<p style="color:red; font-size:14px; margin-top:5px;"><%= loginError %></p>
				<%
				    }
				%>

				<button type="submit">Login</button>

				<div class="signup-text">
					Don’t have an account? <a href="signup.html">Sign up here</a>
				</div>
			</form>

			<!-- RESTAURANT LOGIN FORM -->
			
			<form action="restaurantLogin" method="post" id="restaurantBox">
    <label>Restaurant ID</label>
    <input type="text" name="restaurantId" placeholder="Enter your restaurantId" required>

    <label>Admin User ID</label>
    <input type="number" name="adminUserId" placeholder="Enter your adminUserId" required>

    <% 
        String restErr = (String) request.getAttribute("restaurantError"); 
        if (restErr != null) { 
    %>
        <p style="color:red; font-size:14px; margin:5px 0;"><%= restErr %></p>
    <% } %>

    <button type="submit">Login</button>
</form>

			
			

		</div>
	</div>

	<div class="right-section">
		<div class="quote">
			“Good food is all the sweeter when shared with good friends.” <br><br>
			Join FoodieZone today and order your favorite meals instantly!
		</div>
	</div>

</body>
</html>
