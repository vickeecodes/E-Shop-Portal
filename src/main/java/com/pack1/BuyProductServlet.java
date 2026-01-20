package com.pack1;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



@WebServlet("/buy")
public class BuyProductServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException{
		
		HttpSession session = req.getSession(false);
		String pcode = req.getParameter("pcode");
		if(session==null) {
			req.getRequestDispatcher("CustomerLogin.html").forward(req, res);
		}else {
			ProductBean bean = new BuyProductDAO().buyProduct(pcode);
			session.setAttribute("filterProductBean", bean);
			req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
		}
	}
}