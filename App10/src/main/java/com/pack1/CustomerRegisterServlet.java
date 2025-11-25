package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/creg")
public class CustomerRegisterServlet extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse res )throws ServletException , IOException {
	HttpSession session = req.getSession();
	if(session==null) {
		req.getRequestDispatcher("CustomerLogin.html").forward(req, res);
	}else {
		CustomerBean cb = new CustomerBean();
		cb.setC_uname(req.getParameter("cuname"));
		cb.setC_pwd(req.getParameter("cpwd"));
		cb.setC_fname(req.getParameter("cfname"));
		cb.setC_lname(req.getParameter("clname"));
		cb.setC_addr(req.getParameter("caddr"));
		cb.setC_mid(req.getParameter("cmid"));
		cb.setC_phno(req.getParameter("cphno"));
		int rowCount = new CustomerRegisterDAO().addCustomer(cb);
		if(rowCount>0) {
			req.setAttribute("msg", "Customer Registerad!!");
			req.getRequestDispatcher("CustomerRegister.jsp").forward(req, res);
		}else {
			throw new RuntimeException("Customer NOT Registered!!");
		}
		
	}
	
}
}
