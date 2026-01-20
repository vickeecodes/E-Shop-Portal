package com.pack1;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/clogout")
public class CustomerLogoutServlet extends HttpServlet{
		protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
			HttpSession session = req.getSession();
			if(session==null) {
				req.getRequestDispatcher("CustomerLogin.jsp").forward(req, res);
			}else {
				req.getRequestDispatcher("CustomerLogout.jsp").forward(req, res);
			}
		}
}