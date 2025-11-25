package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProductServletDAO {
	public int updataProduct(String pcode , int qty) {
		System.out.print(pcode+" qty : "+qty);
		int rowCount = 0;
		try {
			Connection con = DBConnect.connect();
			PreparedStatement psmt = con.prepareStatement("UPDATE PRODUCT SET PQTY = PQTY - ? WHERE PCODE = ? AND PQTY>0");
			psmt.setInt(1, qty);
			psmt.setString(2, pcode);
			rowCount = psmt.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}
}
