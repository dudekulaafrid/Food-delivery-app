package com.tap.Servlet1;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpl.Restaurentdaoimpl;
import com.tap.models.Restaurent;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurent")
public class HomeServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			Restaurentdaoimpl impl=new Restaurentdaoimpl();
			List<Restaurent> allrest=impl.allRestaurents();
			for (Restaurent restaurent : allrest) {
				System.out.println(restaurent);
				
			}
			
			req.setAttribute("allrest", allrest);
			RequestDispatcher rd=req.getRequestDispatcher("Restaurent.jsp");
			rd.forward(req, resp);
		
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
