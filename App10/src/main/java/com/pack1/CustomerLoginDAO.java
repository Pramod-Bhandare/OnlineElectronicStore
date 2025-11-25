package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLoginDAO {
public CustomerBean checkLogin( String cuname , String cpwd) {
	CustomerBean cbean = null;
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("SELECT * FROM CUSTOMER WHERE UNAME = ? AND PWORD = ?");
		psmt.setString(1, cuname);
		psmt.setString(2, cpwd);
		ResultSet rs = psmt.executeQuery();
		while(rs.next()) {
			cbean = new CustomerBean();
			cbean.setC_uname(rs.getString(1));
			cbean.setC_pwd(rs.getString(2));
			cbean.setC_fname(rs.getString(3));
			cbean.setC_lname(rs.getString(4));
			cbean.setC_addr(rs.getString(5));
			cbean.setC_mid(rs.getString(6));
			cbean.setC_phno(rs.getString(7));
		}
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return cbean;
}
}
