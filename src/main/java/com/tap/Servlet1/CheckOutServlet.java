package com.tap.Servlet1;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.daoimpl.OdersDaoImpl;
import com.tap.daoimpl.OrderItemDaoImpl;
import com.tap.models.Cart;
import com.tap.models.CartItem;
import com.tap.models.OrderItems;
import com.tap.models.Orders;
import com.tap.models.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/checkout")

public class CheckOutServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession();
		Cart cart=(Cart)session.getAttribute("cart");
		User user=(User)session.getAttribute("user");
		
		
		int retaurentId=(Integer)session.getAttribute("oldrestaurentId");
		
		String address=req.getParameter("address");
		
		String paymentMethod=req.getParameter("paymentMethod");
		
		if(user==null) {
			RequestDispatcher rd=req.getRequestDispatcher("login.html");
			rd.forward(req, resp);
			
		}
		if(cart!=null && user!=null && !cart.getItems().isEmpty()) {
			Orders order=new Orders();
			order.setUser_id(user.getUserId());
			order.setRestaurent_id(retaurentId);
			order.setOrder_date(new Timestamp(System.currentTimeMillis()));
			order.setAddress(address);
			order.setStatus("pending");
			order.setPayment_method(paymentMethod);
			double totalAmount=0.0;
			for (CartItem item : cart.getItems().values()) {
			totalAmount	=totalAmount+ item.getQuantity() * item.getQuantity();
			
				
			}
			order.setTotal_amount(totalAmount);
			OdersDaoImpl orderdaoimpl=new OdersDaoImpl();
			int orderId=orderdaoimpl.addOrders(order);
			for (CartItem item : cart.getItems().values()) {
				int itemId=item.getId();
				int quantity=item.getQuantity();
				double totalPrice=item.getTotalPrice();
				OrderItems orderItem=new OrderItems();
				orderItem.setOrder_id(orderId);
				orderItem.setMenuId(itemId);
				orderItem.setQty(quantity);
				orderItem.setTotal_price(totalPrice);
				 OrderItemDaoImpl orderItemdaoimpl=new OrderItemDaoImpl();
				 orderItemdaoimpl.addOrderItem(orderItem);
				
				
				
					
				}
			session.removeAttribute("cart");
			session.removeAttribute("oldrestaurentId");
			
			
			resp.sendRedirect("orderConformation.jsp");
			
			
			
			
			
		}
		else {
			resp.sendRedirect("cart.jsp");
		}

	}

}
