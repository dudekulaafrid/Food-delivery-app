<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.tap.models.Restaurent"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Food Delivery</title>

<style>
/* GLOBAL */
body {
    margin: 0;
    font-family: 'Segoe UI', sans-serif;
    background: linear-gradient(135deg, #1e1e2f, #2c2c54);
    color: white;
}

/* NAVBAR */
header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 15px 40px;
    background: rgba(0,0,0,0.4);
}

.logo {
    font-size: 22px;
    font-weight: bold;
}

.nav-links {
    display: flex;
    gap: 25px;
    align-items: center;
}

.nav-links a {
    text-decoration: none;
    color: white;
    font-size: 14px;
    transition: 0.3s;
}

.nav-links a:hover {
    color: #ff4d4d;
}

/* CART */
.cart {
    position: relative;
    font-size: 22px;
    cursor: pointer;
}

.cart span {
    position: absolute;
    top: -8px;
    right: -10px;
    background: red;
    font-size: 12px;
    padding: 2px 6px;
    border-radius: 50%;
}

/* HERO */
.hero {
    padding: 30px 40px;
}

.hero h1 {
    margin: 0;
    font-size: 36px;
}

.hero p {
    color: #ccc;
}

/* GRID */
.container {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 20px;
    padding: 20px 40px;
}

/* CARD */
.card {
    background: #2a2a40;
    border-radius: 15px;
    overflow: hidden;
    transition: 0.3s;
}

.card:hover {
    transform: translateY(-5px);
}

.card img {
    width: 100%;
    height: 160px;
    object-fit: cover;
}

.card-content {
    padding: 15px;
}

.title {
    font-weight: bold;
    font-size: 16px;
}

.rating {
    color: #ffd700;
    margin-left: 5px;
}

.desc {
    font-size: 13px;
    color: #bbb;
    margin-top: 5px;
}

.eta {
    font-size: 13px;
    color: #00ffcc;
    margin-top: 8px;
}
</style>
</head>

<body>

<!-- NAVBAR -->
<header>
    <div class="logo">FoodFleet</div>

    <div class="nav-links">
        <a href="#">Home</a>
        <a href="#">Login</a>

        <div class="cart" >
        <a href="cart.jsp">            🛒
            <span>0</span></a>

        </div>

        <a href="#">Profile</a>
    </div>
</header>

<!-- HERO -->
<div class="hero">
    <h1>Discover restaurants you'll love</h1>
    <p>Top rated restaurants with best food and fast delivery</p>
</div>

<!-- RESTAURANTS -->
<div class="container">

    <%
    List<Restaurent> allrest = (List<Restaurent>) request.getAttribute("allrest");

    for (Restaurent restaurent : allrest) {
    %>

    <a href="menu?restaurentId=<%=restaurent.getRestaurantId()%>" style="text-decoration:none; color:white;">
        <div class="card">
            <img src="<%=restaurent.getImage_url()%>" alt="">
            <div class="card-content">
                <div class="title">
                    <%=restaurent.getName()%>
                    <span class="rating">⭐ <%=restaurent.getRating()%></span>
                </div>
                <div class="desc"><%=restaurent.getCuisine()%></div>
                <div class="eta"><%=restaurent.getEta()%></div>
            </div>
        </div>
    </a>

    <%
    }
    %>

</div>

</body>
</html>