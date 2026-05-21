package com.tap.Servlet1;

import java.io.IOException;

import com.tap.daoimpl.MenuDaoimpl;
import com.tap.models.Cart;
import com.tap.models.CartItem;
import com.tap.models.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/cart")

public class CartServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		HttpSession session=req.getSession();
		Cart cart=(Cart)session.getAttribute("cart");
		
		Integer oldrestaurentId=(Integer)session.getAttribute("oldrestaurentId");
		int restaurentId=Integer.parseInt(req.getParameter("restaurentId"));
		
		
		if(cart == null || oldrestaurentId != restaurentId) {
			cart=new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("oldrestaurentId", restaurentId);
		}
		String action=req.getParameter("action");
		if(action.equals("add")) {
			addItemToCart(req,cart);
		}
		else if(action.equals("update")) {
			UpdateItemInCart(req,cart);
		}
		else if(action.equals("remove")) {
			deleteItemsFromCart(req,cart);
		}
		
		resp.sendRedirect("cart.jsp");
		
		
	}

	private void addItemToCart(HttpServletRequest req, Cart cart) {
		int menuid=Integer.parseInt(req.getParameter("menuid"));
		int quantity=Integer.parseInt(req.getParameter("quantity"));
		
		
		MenuDaoimpl impl=new MenuDaoimpl();
		Menu menu=impl.getMenus(menuid);
		String Itemname=menu.getName();
		int price=menu.getPrice();
		CartItem cartItem=new CartItem(menuid, Itemname, price, quantity);
		cart.addItem(cartItem);
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

	private void UpdateItemInCart(HttpServletRequest req, Cart cart) {
		int itemId=Integer.parseInt(req.getParameter("itemId"));
		int quantity=Integer.parseInt(req.getParameter("quantity"));
		cart.updateItem(itemId, quantity);


		
		
	}

	private void deleteItemsFromCart(HttpServletRequest req, Cart cart) {
		
		
		int itemId=Integer.parseInt(req.getParameter("itemId"));
		cart.removeItem(itemId);

	}
	
		
	
	}

