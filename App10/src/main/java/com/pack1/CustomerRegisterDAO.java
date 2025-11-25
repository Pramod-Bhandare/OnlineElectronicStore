package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerRegisterDAO {
public int addCustomer(CustomerBean cb) {
	int rowCount = 0;
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("INSERT INTO CUSTOMER VALUES(?, ?, ?, ?, ?, ?, ?)");
		psmt.setString(1, cb.getC_uname());
		psmt.setString(2, cb.getC_pwd());
		psmt.setString(3, cb.getC_fname());
		psmt.setString(4, cb.getC_lname());
		psmt.setString(5, cb.getC_addr());
		psmt.setString(6, cb.getC_mid());
		psmt.setString(7, cb.getC_phno());
		rowCount = psmt.executeUpdate();
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rowCount;
}
}
