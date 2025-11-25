package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/productBuy")
public class UpdateProductServlet1 extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req , HttpServletResponse res) throws ServletException , IOException {
	
	int qty = Integer.parseInt(req.getParameter("pqty"));
	double price = Double.parseDouble(req.getParameter("pprice"));//extra
	String pcode = req.getParameter("pcode");
	System.out.println("Pcode : " + pcode+" "+qty);
	HttpSession session = req.getSession();
	if(session == null) {
		session.setAttribute("msg", "Order Failed!!!");
		req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
		
	}else {
		
		int rowCount = new UpdateProductServletDAO().updataProduct(pcode, qty);
		System.out.println("rowCount : " + rowCount);
		if(rowCount>0) {
			req.setAttribute("qty", qty);
			req.setAttribute("pprice", price);//extra
			req.getRequestDispatcher("ConformOrder.jsp").forward(req, res);
		}else {
			session.setAttribute("msg", "Order Failed!!!");
			req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
		}
		
	}
}
}
