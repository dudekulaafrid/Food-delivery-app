<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.tap.models.Menu"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Food Menu</title>
<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f5f5f5;
	margin: 0;
	padding: 20px;
}

h1 {
	text-align: center;
	margin-bottom: 20px;
}

.menu-container {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
	gap: 20px;
}

.card {
	background: white;
	border-radius: 10px;
	overflow: hidden;
	box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
	transition: transform 0.2s;
}

.card:hover {
	transform: scale(1.03);
}

.card img {
	width: 100%;
	height: 160px;
	object-fit: cover;
}

.card-content {
	padding: 15px;
}

.card h3 {
	margin: 0 0 5px;
}

.rating {
	color: #ff9800;
	font-size: 14px;
	margin-bottom: 5px;
}

.description {
	font-size: 13px;
	color: #555;
	margin-bottom: 10px;
}

.price {
	font-weight: bold;
	margin-bottom: 10px;
}

button {
	width: 100%;
	padding: 8px;
	background-color: #ff4d4d;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
}

button:hover {
	background-color: #e60000;
}
</style>
</head>
<body>

	<h1>Food Menu</h1>

	<div class="menu-container">

		<!-- Repeat this card 10 times -->



		<%
		List<Menu> allrest = (List<Menu>) request.getAttribute("allrest");
		for (Menu menu : allrest) {
		%>
		<div class="card">
			<img
				src="<%=menu.getImage() %>"
				alt="No image addes">
			<div class="card-content">
				<h3><%=menu.getName()%></h3>
				<div class="rating"><%=menu.getRating()%></div>
				<div class="description"><%=menu.getDescription()%></div>
				<div class="price"><%=menu.getPrice()%></div>


				<form action="cart" method="post">
					<input type="hidden" name="menuid" value="<%=menu.getMenu_id()%>">
					<input type="hidden" name="quantity" value=1> 
					<input type="hidden" name="restaurentId" value="<%=menu.getRestaurent_id()%>">
					<input type="hidden" name="action" value="add"> 
					<input type="submit" value="Add to Cart">


				</form>

			</div>
		</div>
		<%
		}
		%>






	</div>

</body>
</html>