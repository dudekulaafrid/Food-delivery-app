<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.tap.models.Cart" %>
    <%
Cart cart = (Cart) session.getAttribute("cart");
if (cart == null) {
    cart = new Cart();
    session.setAttribute("cart", cart);
}
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background-color: #f5f5f5;
    }

    .container {
        max-width: 900px;
        margin: 40px auto;
        display: flex;
        gap: 20px;
    }

    .left, .right {
        background: #fff;
        border-radius: 10px;
        padding: 20px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    }

    .left {
        flex: 2;
    }

    .right {
        flex: 1;
        height: fit-content;
    }

    h2 {
        margin-bottom: 20px;
    }

    label {
        display: block;
        margin-top: 15px;
        font-weight: bold;
    }

    textarea, select {
        width: 100%;
        padding: 10px;
        margin-top: 8px;
        border-radius: 6px;
        border: 1px solid #ccc;
        font-size: 14px;
    }

    .payment-options {
        margin-top: 10px;
    }

    .payment-options div {
        margin: 8px 0;
    }

    .btn {
        width: 100%;
        padding: 12px;
        margin-top: 20px;
        border: none;
        border-radius: 6px;
        background-color: #fc8019;
        color: white;
        font-size: 16px;
        cursor: pointer;
    }

    .btn:hover {
        background-color: #e56f0f;
    }

    .summary-item {
        display: flex;
        justify-content: space-between;
        margin: 10px 0;
    }

    .total {
        font-weight: bold;
        font-size: 18px;
        border-top: 1px solid #ddd;
        padding-top: 10px;
    }
</style>
</head>

<body>

<div class="container">

    <!-- LEFT SIDE -->
    <div class="left">
        <h2>Checkout</h2>

        <form action="proceed.jsp" method="post">

            <label for="address">Delivery Address</label>
            <textarea id="address" name="address" rows="4" required></textarea>

            <label for="paymentMethod">Payment Method</label>
            <select name="paymentMethod" id="paymentMethod" required>
                <option value="">Select Payment</option>
                <option value="Credit Card">Credit Card</option>
                <option value="Debit Card">Debit Card</option>
                <option value="Cash on Delivery">Cash on Delivery</option>
            </select>

            <input type="submit" value="Place Order" class="btn">

        </form>
    </div>

    <!-- RIGHT SIDE -->
    <div class="right">
        <h2>Order Summary</h2>

        <div class="summary-item">
            <span>Item Total</span>
            <span><%=cart.getToalPrice()%></span>
            
        </div>

        <div class="summary-item">
            <span>Delivery Fee</span>
            <%int delivaryFees=40; %>
            <span>40</span>
        </div>

        <div class="summary-item">
            <span>Taxes</span>
            <%int taxes=20; %>
            <span>20</span>
        </div>

        <div class="summary-item total">
        <%double total=delivaryFees+taxes+cart.getToalPrice(); %>
            <span>Total</span>
            <span><%=total %></span>
        </div>
    </div>

</div>

</body>
</html>