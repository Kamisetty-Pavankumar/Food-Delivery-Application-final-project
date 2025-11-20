<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    	<%@ page import="com.tap.model.Cart, com.tap.model.CartItem" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Cart Page</title>
    <style>
      * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: "Poppins", sans-serif;
      }

      body {
        background: linear-gradient(135deg, #fff3e0, #f1f8e9);
        padding: 30px;
        min-height: 100vh;
      }

      h1 {
        text-align: center;
        margin-bottom: 30px;
        color: #2c3e50;
        font-size: 2em;
        background: linear-gradient(90deg, #ff6600, #ffbb33);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;
      }

      .cart-container {
        display: flex;
        flex-direction: column;
        gap: 20px;
        align-items: center;
      }

      .cart-item {
        background: linear-gradient(135deg, #ffffff, #fff9f0);
        border-radius: 14px;
        box-shadow: 0 6px 14px rgba(0, 0, 0, 0.1);
        padding: 20px;
        width: 90%;
        max-width: 750px;
        display: flex;
        justify-content: space-between;
        align-items: center;
        transition: transform 0.3s, box-shadow 0.3s;
      }

      .cart-item:hover {
        transform: translateY(-5px);
        box-shadow: 0 8px 18px rgba(0, 0, 0, 0.15);
      }

      .item-details {
        flex: 1;
      }

      .item-details p {
        margin-bottom: 8px;
        font-size: 15px;
        color: #34495e;
      }

      .item-details strong {
        color: #2c3e50;
      }

      .quantity-control {
        display: flex;
        align-items: center;
        gap: 10px;
        background: #fff3e0;
        padding: 6px 10px;
        border-radius: 30px;
      }

      .quantity-control button {
        width: 35px;
        height: 35px;
        border: none;
        border-radius: 50%;
        font-size: 18px;
        cursor: pointer;
        color: white;
        background: linear-gradient(135deg, #ff6600, #ff9933);
        transition: 0.3s;
        font-weight: bold;
      }

      .quantity-control button:hover {
        background: linear-gradient(135deg, #ff9933, #ff6600);
      }

      .quantity-control span {
        font-weight: 600;
        color: #2c3e50;
        min-width: 25px;
        text-align: center;
        display: inline-block;
        font-size: 16px;
      }

      /* Bottom Buttons */
      .cart-buttons {
        display: flex;
        justify-content: center;
        gap: 20px;
        margin-top: 50px;
      }

      .cart-buttons button {
        padding: 12px 25px;
        border: none;
        border-radius: 10px;
        cursor: pointer;
        font-size: 16px;
        font-weight: 600;
        color: white;
        transition: 0.3s;
        box-shadow: 0 4px 10px rgba(0, 0, 0, 0.2);
      }
      

      .add-more {
      padding: 12px 25px;
        border: none;
        border-radius: 10px;
        cursor: pointer;
        font-size: 16px;
        font-weight: 600;
        color: white;
        transition: 0.3s;
        box-shadow: 0 4px 10px rgba(0, 0, 0, 0.2);
        background: linear-gradient(135deg, #43a047, #66bb6a);
      }

      .add-more:hover {
        background: linear-gradient(135deg, #2e7d32, #43a047);
      }

      .checkout {
        background: linear-gradient(135deg, #ff6600, #ff944d);
      }

      .checkout:hover {
        background: linear-gradient(135deg, #e65c00, #ff6600);
      }

      footer {
        text-align: center;
        margin-top: 50px;
        color: #555;
        font-size: 14px;
      }
    </style>
  </head>
  <body>
    <h1>🛒 Your  Cart</h1>

    <div class="cart-container">
    
    <%
    Cart cart = (Cart) session.getAttribute("cart");
    Integer restaurantId = (Integer) session.getAttribute("restaurantId");
    
    if( cart != null && !cart.getItems().isEmpty()){
    	
    	 for(CartItem item : cart.getItems().values()){
    		 %>
    		 
    		 <div class="cart-item">
        <div class="item-details">
          <p><strong>Item ID:</strong> <%= item.getItemId() %></p>
          <p><strong>Item Name:</strong><%= item.getItemName() %> </p>
          <p><strong>Price:</strong> ₹ <%= item.getPrice()*item.getQuantity() %></p>
        
        <div class="quantity-control">
        <form action="cart" method="post" style="display: inline;">
        <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
          <button class="quantity-btn">+</button>
        </form>
        
          <p><%= item.getQuantity() %></p>
          
          <form action="cart" method="post" style="display: inline;">
          <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
           <input type="hidden" name="action" value="update">
           <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
          <button class="quantity-btn" <%if(item.getQuantity() == 1) { %>
          disabled <%} %>>-</button>
           
          </form>
        </div>
      </div>
      
      <form action="cart" method="post">
       <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
       <input type="hidden" name="action" value="remove">
       <button class="add-more">Remove</button>
      
      </form>
   </div>
    		 
    	 <% 
    	 } 
    %>
    <div class="total">Grand Total: ₹<%=cart.getTotalPrice() %></div>
    <div class="add-more-items">
    <a href="menu?restaurantId=<%= session.getAttribute("restaurantId") %>" class="add-more">➕ Add More Items</a>
    </div>
    <%
    }else{
    %>   
   <p style="text-align: center; color: #757575; margin-top: 50px;">🛒 Your cart is empty. Redirecting to home...</p>
    <script>
        setTimeout(function(){
            window.location.href = "home";
        }, 2000);
    </script>
      <%
    }
      %>
    <%
    if(session.getAttribute("cart") != null){
    %>
    <form action="checkout.jsp" method="post">
    <input type="submit" value="Proceed to Checkout" class="add-more">
    </form>
    <%
    }
    %>


    </div>

  </body>
</html>
    	