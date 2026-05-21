<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order Confirmed</title>
</head>
<body>
    <h1>✅ Order Placed Successfully!</h1>
    <p><strong>Delivery Address:</strong> <%= request.getParameter("address") %></p>
    <p><strong>Payment Method:</strong> <%= request.getParameter("paymentMethod") %></p>
    <a href="cart.jsp">← Back to Cart</a>
</body>
</html>