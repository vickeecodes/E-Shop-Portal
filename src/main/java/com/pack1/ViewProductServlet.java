package com.pack1;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/view")
public class ViewProductServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		ArrayList<ProductBean> list = new ViewProductDAO().ViewProductData();
		
		HttpSession session = req.getSession();
		System.out.println("LIST FETCHED "+list);
		if(session==null) {
			req.getRequestDispatcher("AdminLogin.html").forward(req, res);
		}else {
			if(list==null) {
				req.setAttribute("msg", "Data not found");
				req.getRequestDispatcher("AddProduct.jsp").forward(req, res);
			}else {
				session.setAttribute("productBeanList", list);
				req.getRequestDispatcher("ViewProduct.jsp").forward(req, res);
			}
		}
	}
}