<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    // SECURITY CHECK – If no login, redirect to login page
    if (session.getAttribute("restaurantId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<title>Restaurant Dashboard</title>

<style>
/* ----------- GLOBAL PAGE STYLING ----------- */
body {
    font-family: "Segoe UI", Arial, sans-serif;
    background: linear-gradient(to bottom right, #f4c68d, #f7d7a8);
    margin: 0;
    padding: 0;
}

/* ----------- MAIN CONTAINER ----------- */
.container {
    display: flex;
    justify-content: space-between;
    align-items: center;
    height: 100vh;
    padding: 0 80px;
}

/* ----------- LEFT CARD ----------- */
.card {
    background: #ffffffea; /* Milky white */
    padding: 40px;
    border-radius: 18px;
    width: 420px;
    box-shadow: 0 10px 25px rgba(0,0,0,0.15);
    animation: fadeIn 0.6s ease-out;
}

/* ----------- HEADING ----------- */
h2 {
    font-size: 30px;
    color: #2a2a2a;
    margin-bottom: 15px;
}

/* ----------- DESCRIPTION TEXT ----------- */
.description-text {
    font-size: 16px;
    color: #555;
    line-height: 1.5;
    margin-bottom: 25px;
}

/* ----------- INPUT FIELD ----------- */
input {
    padding: 12px;
    width: 100%;
    margin: 12px 0;
    border: 1.8px solid #ccc;
    border-radius: 6px;
    font-size: 15px;
    transition: 0.3s;
}

input:focus {
    border-color: #FC8019;
    box-shadow: 0 0 5px #fc7f1991;
    outline: none;
}

/* ----------- BUTTONS ----------- */
button {
    padding: 12px 22px;
    background: #FC8019;
    border: none;
    color: white;
    border-radius: 6px;
    font-size: 16px;
    cursor: pointer;
    transition: 0.3s ease;
    font-weight: 600;
    width: 100%;
}

button:hover {
    background: #e86f12;
    transform: translateY(-2px);
}

/* ----------- CREATE RESTAURANT BUTTON ----------- */
.create-btn {
    margin-top: 20px;
    background: #28a745;
}

.create-btn:hover {
    background: #1e8a38;
}

/* ----------- RIGHT SIDE IMAGE ----------- */
.chef-img {
    width: 430px;
    height: auto;
    animation: fadeInRight 0.9s ease-out;
}

/* ----------- ANIMATIONS ----------- */
@keyframes fadeIn {
    from { opacity: 0; transform: translateY(15px); }
    to { opacity: 1; transform: translateY(0); }
}

@keyframes fadeInRight {
    from { opacity: 0; transform: translateX(40px); }
    to { opacity: 1; transform: translateX(0); }
}
</style>

</head>
<body>

<div class="container">

    <!-- LEFT CARD -->
    <div class="card">

        <h2>Restaurant Dashboard</h2>

        <div class="info-box">
            <strong>Restaurant Name:</strong> 
            <%= session.getAttribute("restaurantName") %>
        </div>

        <div class="info-box">
            <strong>Restaurant ID:</strong> 
            <%= session.getAttribute("restaurantId") %>
        </div>

        <div class="info-box">
            <strong>Admin User ID:</strong> 
            <%= session.getAttribute("adminUserId") %>
        </div>

        <p class="description-text">
            Manage your restaurant on FoodZone.<br>
            Update your menu, edit food items, track orders, and more!
        </p>

        <!-- 🔥 NO INPUT FIELD HERE ANYMORE -->
        <!-- 🔥 Menu will open using session restaurantId -->
        <form action="restaurantMenu" method="get">
            <input type="hidden" 
                   name="restaurantId" 
                   value="<%= session.getAttribute("restaurantId") %>" />
            <button type="submit">Show Menu</button>
        </form>

    </div>

    <img src="imgaes/chef2.png" class="chef-img" alt="Chef Image">

</div>

</body>
</html>
