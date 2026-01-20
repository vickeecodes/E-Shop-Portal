package com.pack1;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



@WebServlet("/clogin")
public class CustomerLoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException
	{
		String uname = req.getParameter("uname");
		String pass = req.getParameter("password");
		
		System.out.println(uname+" servlet "+pass);
		CustomerBean bean = new CustomerLoginDAO().checkCustomerLogin(uname, pass);
		
		if(bean==null) {
			req.getRequestDispatcher("CustomerLogin.html").forward(req, res);
		}
		else 
		{
			HttpSession session = req.getSession();
			session.setAttribute("CustomerBean", bean);
			
			req.getRequestDispatcher("CustomerHome.jsp").forward(req, res);
		}
	}
}