package com.pack1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



@WebServlet("/update")
public class UpdateProductServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		
		if(session==null) {
			req.getRequestDispatcher("AdminLogin.html").forward(req, res);
		}else {
			String pcode = req.getParameter("pcode");
			System.out.println(pcode);
			
			ArrayList<ProductBean> al = (ArrayList<ProductBean>) session.getAttribute("productBeanList");
			Iterator<ProductBean> i = al.iterator();
			System.out.println(al);
			ProductBean pb = null;
			
			while(i.hasNext()) {
				pb = i.next();
				if(pcode.equals(pb.getPcode())) {
					break;
				}
			}
			
			pb.setPrice(Double.parseDouble(req.getParameter("pprice")));
			pb.setQty(Integer.parseInt(req.getParameter("pqty")));
			
			int rc = new UpdateProductDAO().upadateProduct(pb);
			if(rc>0) {
				req.setAttribute("msg", "Product Inventory Update!!!");
				req.getRequestDispatcher("UpdateProduct.jsp").forward(req, res);
			}else {
				throw new RuntimeException("Product inventory updation feiled..");
			}
		}
	}
}