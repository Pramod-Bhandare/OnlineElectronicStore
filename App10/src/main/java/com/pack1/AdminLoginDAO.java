package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginDAO {
	public AdminBean checklogin(String uname , String upwd) {
		AdminBean abean = null;
		
		try {
			Connection con = DBConnect.connect();
			PreparedStatement psmt = con.prepareStatement("SELECT * FROM ADMIN WHERE UNAME = ? AND PWORD = ?");
			psmt.setString(1, uname);
			psmt.setString(2, upwd);
			ResultSet rs = psmt.executeQuery();
			while(rs.next()) {
				abean = new AdminBean();
				abean.setA_uname(rs.getString(1));
				abean.setA_pwd(rs.getString(2));
				abean.setA_fname(rs.getString(3));
				abean.setA_lname(rs.getString(4));
				abean.setA_ddr(rs.getString(5));
				abean.setA_mail(rs.getString(6));
				abean.setA_phno(rs.getString(7));
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return abean;
	}

}
