package com.tap.Servlet1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.Session;
import com.tap.util.Dbconnection;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/LoginServlet1")
public class LoginServlet1 extends HttpServlet {
    int count = 3; // Note: Shared across all users

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // 1. Use try-with-resources to ensure DB resources close
        try (Connection con = Dbconnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement("select * from user where username=?")) {
            
            pstmt.setString(1, username);
            ResultSet res = pstmt.executeQuery();
            HttpSession ses=req.getSession();
            ses.setAttribute("username", username);

            if (res.next()) {
                String dbpassword = res.getString("password");

                if (password.equals(dbpassword)) {
                    // SUCCESS
                    HttpSession session = req.getSession();
                    session.setAttribute("username", username);
                    RequestDispatcher rd = req.getRequestDispatcher("restaurent");
                    rd.forward(req, resp);
                } else {
                    // 2. CHANGE: Handle wrong password (previously resulted in empty page)
                    handleInvalidLogin(req, resp);
                }
            } else {
                // 3. CHANGE: Handle user not found (previously handled by count)
                handleInvalidLogin(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Helper method to consolidate error handling
    private void handleInvalidLogin(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (count > 0) {
            resp.setContentType("text/html");
            PrintWriter out = resp.getWriter();
            out.println("<font color='red'>Invalid username or password. " + count + " attempts left.</font>");
            
            count--;
            RequestDispatcher rd = req.getRequestDispatcher("LoginPage.html");
            rd.include(req, resp);
        } else {
            resp.sendRedirect("callingServlet1");
        }
    }
}