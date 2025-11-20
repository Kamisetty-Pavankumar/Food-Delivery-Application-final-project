<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Checkout Page</title>
    <style>
      * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: "Poppins", sans-serif;
      }

      body {
        background: linear-gradient(135deg, #fff3e0, #f1f8e9);
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        padding: 30px;
      }

      .checkout-container {
        background: #fff;
        border-radius: 15px;
        box-shadow: 0 8px 18px rgba(0, 0, 0, 0.15);
        width: 100%;
        max-width: 500px;
        padding: 30px 25px;
      }

      h2 {
        text-align: center;
        margin-bottom: 25px;
        font-size: 26px;
        background: linear-gradient(90deg, #ff6600, #ffbb33);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;
      }

      label {
        display: block;
        margin-bottom: 8px;
        font-weight: 600;
        color: #333;
      }

      input,
      textarea,
      select {
        width: 100%;
        padding: 10px 12px;
        border-radius: 8px;
        border: 1px solid #ccc;
        margin-bottom: 15px;
        font-size: 15px;
        outline: none;
        transition: border-color 0.3s, box-shadow 0.3s;
      }

      input:focus,
      textarea:focus,
      select:focus {
        border-color: #ff6600;
        box-shadow: 0 0 5px rgba(255, 102, 0, 0.3);
      }

      textarea {
        resize: none;
        height: 80px;
      }

      select {
        background-color: #fffdf9;
        cursor: pointer;
      }

      .place-order-btn {
        width: 100%;
        background: linear-gradient(135deg, #ff6600, #ff944d);
        color: white;
        border: none;
        border-radius: 10px;
        padding: 12px;
        font-size: 17px;
        font-weight: 600;
        cursor: pointer;
        transition: 0.3s;
        box-shadow: 0 4px 10px rgba(0, 0, 0, 0.2);
      }

      .place-order-btn:hover {
        background: linear-gradient(135deg, #e65c00, #ff6600);
      }

 
    </style>
  </head>

  <body>
    <div class="checkout-container">
      <h2>🧾 Checkout</h2>

      <form action="checkout" method="post">
        <label for="name">Full Name</label>
        <input
          type="text"
          id="name"
          name="name"
          placeholder="Enter your full name"
          required
        />

        <label for="address">Delivery Address</label>
        <textarea
          id="address"
          name="address"
          placeholder="Enter your delivery address"
          required
        ></textarea>

        <label for="phone">Phone Number</label>
        <input
          type="tel"
          id="phone"
          name="phone"
          placeholder="Enter your phone number"
          required
        />

        <label for="payment">Payment Method</label>
        <select id="payment" name="paymentMethod" required>
          <option value="" disabled selected>Select a payment method</option>
          <option value="COD">Cash on Delivery</option>
          <option value="CARD">Credit / Debit Card</option>
          <option value="UPI">UPI Payment</option>
          <option value="WALLET">Wallet (Paytm / PhonePe / GPay)</option>
        </select>

        <button type="submit" class="place-order-btn">Place Order</button>
      </form>

      
    </div>
  </body>
</html>
