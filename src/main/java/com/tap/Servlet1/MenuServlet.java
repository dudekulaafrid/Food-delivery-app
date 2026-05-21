package com.tap.Servlet1;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpl.MenuDaoimpl;
import com.tap.models.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/menu")
public class MenuServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		MenuDaoimpl impl=new MenuDaoimpl();
		int restaurentId = Integer.parseInt(req.getParameter("restaurentId"));
		List<Menu> allrest=impl.getMenuByRestid(restaurentId);
		for (Menu menu : allrest) {
			System.out.println(menu);
			
		}
		req.setAttribute("allrest", allrest);
		RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
		

	}

}
