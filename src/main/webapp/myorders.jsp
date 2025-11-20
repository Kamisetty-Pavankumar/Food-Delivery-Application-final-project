<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Order"%>
<!DOCTYPE html>
<html>
<head>
<title>My Orders</title>

<style>



    body {
        font-family: 'Poppins', Arial, sans-serif;
        background: #f2f2f2;      
        margin: 0;
        padding: 0;
    }

    h2 {
        text-align: center;
        margin-top: 25px;
        font-size: 28px;
        font-weight: 700;
        color: #282c3f;          
    }

    .orders-container {
        width: 75%;
        margin: 30px auto;
    }

    .order-card {
        background: #ffffff;       
        border-radius: 14px;
        margin-bottom: 25px;
        padding: 20px 26px;
        box-shadow: 0 4px 14px rgba(0,0,0,0.12);
        border-left: 8px solid #FC8019;   
        transition: 0.25s ease;
    }

    .order-card:hover {
        background: #fff5e6;     
        transform: translateY(-4px);
        box-shadow: 0 8px 20px rgba(0,0,0,0.20);
    }

    .order-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 10px;
    }

    .order-id {
        font-size: 20px;
        font-weight: 600;
        color: #282c3f;
    }

    .order-status {
        background: #ffe6cc;
        padding: 6px 12px;
        border-radius: 18px;
        font-size: 13px;
        color: #FC8019;           
        font-weight: 600;
    }

    .order-info p {
        margin: 7px 0;
        font-size: 15px;
        color: #686b78;          
    }

    .amount {
        margin-top: 12px;
        font-size: 18px;
        font-weight: 700;
        color: #0a8f08;          
    }

    .no-orders {
        margin-top: 60px;
        text-align: center;
        font-size: 22px;
        color: #686b78;
    }



</style>
</head>
<body>

	<h2>My Orders</h2>

	<div class="orders-container">

		<%
List<Order> orders = (List<Order>) request.getAttribute("orders");

if (orders == null || orders.isEmpty()) {
%>
		<div class="no-orders">No past orders found!</div>
		<%
} else {
    for (Order order : orders) {
%>

		<div class="order-card">

			<div class="order-header">
				<div class="order-id">
					Order #<%= order.getOrderId() %></div>
				<div class="order-status"><%= order.getStatus() %></div>
			</div>

			<div class="order-info">
				<p>
					<strong>Order Date:</strong>
					<%= order.getOrderdate() %></p>
				<p>
					<strong>Restaurant ID:</strong>
					<%= order.getRestaurantId() %></p>
				<p>
					<strong>Payment Mode:</strong>
					<%= order.getPaymentMode() %></p>
			</div>

			<div class="amount">
				Total Amount: ₹
				<%= order.getTotalAmount() %>
			</div>

		</div>

		<%
    }
}
%>

	</div>

</body>
</html>
