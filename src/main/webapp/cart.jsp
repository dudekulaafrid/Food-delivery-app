<%@page import="com.tap.models.CartItem"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.tap.models.Cart, com.tap.models.CartItem" %>
    
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Cart Page</title>

  <style>
    body {
      font-family: 'Segoe UI', sans-serif;
      background: linear-gradient(to right, #ffecd2, #fcb69f);
      margin: 0;
    }

    /* Title outside */
    .page-title {
      text-align: center;
      margin-top: 30px;
      font-size: 32px;
      font-weight: bold;
      color: #333;
    }

    .cart-container {
      width: 60%;
      margin: 20px auto;
      background: #fff;
      padding: 25px;
      border-radius: 15px;
      box-shadow: 0 10px 25px rgba(0,0,0,0.15);
    }

    .cart-item {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 15px;
      border-radius: 10px;
      margin-bottom: 15px;
      background: #fafafa;
      transition: 0.3s;
    }

    .cart-item:hover {
      background: #f1f1f1;
      transform: scale(1.01);
    }

    .item-details {
      display: flex;
      flex-direction: column;
    }

    .item-name {
      font-size: 18px;
      font-weight: 600;
    }

    .item-price {
      color: #777;
      margin-top: 5px;
    }

    .cart-quantity {
      display: flex;
      align-items: center;
      background: #eee;
      border-radius: 8px;
      overflow: hidden;
    }

    .btn {
      width: 35px;
      height: 35px;
      border: none;
      background: #ff4d4d;
      color: white;
      font-size: 18px;
      cursor: pointer;
    }

    .btn:hover {
      background: #e60000;
    }

    .quantity {
      padding: 0 15px;
      font-weight: bold;
    }

    .cart-total {
      margin-top: 20px;
      padding-top: 15px;
      border-top: 2px solid #eee;
      text-align: right;
    }

    .cart-total h3 {
      margin-bottom: 10px;
    }

    .checkout-btn {
      padding: 12px 25px;
      background: linear-gradient(to right, #28a745, #218838);
      color: white;
      border: none;
      border-radius: 8px;
      font-size: 16px;
      cursor: pointer;
      transition: 0.3s;
    }

    .checkout-btn:hover {
      transform: scale(1.05);
    }
  </style>
</head>

<body>

<h1 class="page-title">Your Cart</h1>

<div class="cart-container">

  <%
  Cart cart=(Cart)session.getAttribute("cart");
  Integer restaurentId=(Integer)session.getAttribute("oldrestaurentId");
  if(cart!=null && !cart.getItems().isEmpty()){
	  for(CartItem item:cart.getItems().values()){
		  %>
		    <div class="cart-item">
		    <h3><%=item.getName() %></h3>
		    <p>Price:<%=item.getPrice() %></p>
		    <p>Total:<%=item.getTotalPrice() %></p>
		    
		  


    
    </div>

    <div class="cart-quantity">
    <form action="cart" method="post"  style="display: inline;">
    <input type="hidden" name="itemId" value="<%=item.getId()%>">
    <input type="hidden" name="restaurentId" value="<%=restaurentId%>">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="quantity" value="<%=item.getQuantity() + 1%>">
	<button class="quantity-btn">+</button>
	    

    </form>
    <p><%=item.getQuantity() %></p>
    <form action="cart" method="post"  style="display: inline;">
    <input type="hidden" name="itemId" value="<%=item.getId()%>">
    <input type="hidden" name="restaurentId" value="<%=restaurentId%>">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="quantity" value="<%=item.getQuantity() - 1%>">
	<button class="quantity-btn" <%if(item.getQuantity()==1) {%> disabled<%} %>>-</button>
	    

    </form>
    

  </div>
  
  
  <form action="cart" method="post">
      <input type="hidden" name="itemId" value="<%=item.getId()%>">
    <input type="hidden" name="restaurentId" value="<%=restaurentId%>">
    <input type="hidden" name="action" value="remove">
	<button class="remove-btn">Remove</button>
	    

    </form>


  </div>
  
  
  <%} %>
  
  
  
  
  <div class="cart-total">
  GrandTotal: <%=cart.getToalPrice() %>

  </div>
    <div class="add-more-items">
  <a href="menu?restaurentId=<%=session.getAttribute("oldrestaurentId")%>" class="btn-add-more-item-btn">add More Items</a>
  

  </div>
  
  <% } 
  else { 
  %>
  <p style="text-align: center;">Your Cart is Empty.</p>
<div class="add-more-items">
  <a href="restaurent" class="btn-add-more-item-btn">add Items</a>

  </div>
  <%}
  %>
  <%
  if(session.getAttribute("cart")!=null){
	  
  }
  %>
  <form action="checkout.jsp" method="post">
  <input type="submit" value="proceed to checkOut" class ="btn-proceed-to-check-out-btn">
  
  </form>
    


</body>
</html>