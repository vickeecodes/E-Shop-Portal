package com.pack1;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



@WebServlet("/buyproduct")
public class BuyInitialProductServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException
	{
		int qty = Integer.parseInt(req.getParameter("pqty"));
		String pcode = req.getParameter("pcode");
		double price = Double.parseDouble(req.getParameter("pprice"));
		System.out.println(qty);
		System.out.println(pcode);
		
		HttpSession session = req.getSession(false);
		
		if(session==null) 
		{
			session.setAttribute("msg","Order Field....");
			req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
		}
		else 
		{
			int rc = new BuyInitialProductDAO().buyInitialProduct(pcode, qty);
			if(rc>0)
			{
				req.setAttribute("qty", qty);
				req.setAttribute("price", price);
				req.getRequestDispatcher("OrderConfirmed.jsp").forward(req, res);
			}else {
				session.setAttribute("mgf","Order Feild....");
				req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
			}
		}
	}
}