<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import="java.util.List,com.tap.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Menu Page</title>
  <style>
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
      font-family: "Poppins", sans-serif;
    }

    body {
      background-color: #f9f9f9;
      padding: 30px;
    }

    h1 {
      text-align: center;
      margin-bottom: 30px;
      color: #333;
    }

    .menu-container {
      display: flex;
      flex-direction: column;
      gap: 20px;
      align-items: center;
    }

    .menu-card {
      display: flex;
      align-items: center;
      background-color: #fff;
      border-radius: 12px;
      box-shadow: 0 4px 10px rgba(0,0,0,0.1);
      width: 90%;
      max-width: 700px;
      overflow: hidden;
      transition: transform 0.3s;
    }

    .menu-card:hover {
      transform: translateY(-3px);
    }

    .menu-card img {
      width: 200px;
      height: 150px;
      object-fit: cover;
      padding:8px;
      border-top-left-radius: 12px;
      border-bottom-left-radius: 12px;
    }

    .menu-info {
      padding: 15px 20px;
      flex: 1;
    }

    .menu-info h3 {
      font-size: 20px;
      color: #222;
      margin-bottom: 8px;
    }

    .menu-info p {
      font-size: 14px;
      color: #666;
      margin-bottom: 10px;
    }

    .price-rating {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 10px;
    }

    .price {
      font-weight: bold;
      color: #27ae60;
      font-size: 16px;
    }

    .rating {
      background: #ffd700;
      padding: 3px 8px;
      border-radius: 6px;
      font-size: 13px;
    }

    .add-btn {
      background-color: #ff6600;
      color: white;
      border: none;
      padding: 8px 14px;
      border-radius: 8px;
      cursor: pointer;
      font-weight: 600;
      transition: 0.3s;
    }

    .add-btn:hover {
      background-color: #e65c00;
    }
  </style>
</head>
<body>

  <h1>🍴 Our Menu</h1>

  <div class="menu-container">
  
  <%
  List<Menu> allRestaurantMenu = (List<Menu>)request.getAttribute("allRestaurantMenu");
  
  for (Menu menu : allRestaurantMenu) {
		%>
	  <div class="menu-card">
      <img src="<%= menu.getImagePath() %>" alt="Pizza">
      <div class="menu-info">
        <h3><%= menu.getItemName() %></h3>
        <div class="price-rating">
          <span class="price">₹<%= menu.getPrice() %></span>
          <span class="rating">⭐ <%= menu.getRatings() %></span>
        </div>
        <p><%= menu.getDescription() %></p>
        
        
        <form action="cart" method="post">
        <input type="hidden" name="itemId" value="<%= menu.getMenuId() %>" >
        <input type="hidden" name="quantity" value="1" min="1" >
        <input type="hidden" name="restaurantId" value="<%= menu.getRestaurantId() %>" >
        <input type="hidden" name="action" value="add" >
       <button type="submit" class="add-btn">Add to cart</button>
        </form>
        
        
        
       
      </div>
    </div>
	<% }
  %>
  
  
  
  
    
  </div>

</body>
</html>
