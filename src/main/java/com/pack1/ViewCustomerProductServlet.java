package com.pack1;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cpview")
public class ViewCustomerProductServlet extends HttpServlet{
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		HttpSession session =  req.getSession(false);
		if(session==null) {
			req.getRequestDispatcher("CustomerLogin.html").forward(req, res);
		}else {
			ArrayList<ProductBean> list = new ViewCustomerProductsDAO().viewProduct();
			session.setAttribute("ProdcutBeanList", list);
			req.getRequestDispatcher("ViewCustomerProduct.jsp").forward(req, res);
		}
	}
}