package com.tap.Servlet1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/callingServlet1")
public class servlet1 extends HttpServlet {
    
    // Add this so the redirect works!
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	HttpSession session=req.getSession();
    	resp.setContentType("text/html");
        String username=(String)session.getAttribute("username");
        PrintWriter out = resp.getWriter();
        out.println("<h2>Hey <b>" + username + "</b>,<b> Attempts over contact admin!!!!</b></h2>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp); // Forward POST to the same logic
    }
}