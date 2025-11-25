package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteProductDAO {
public int deleteProduct(String pcode) {
	int rowCount = 0;
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("DELETE FROM PRODUCT WHERE PCODE =?");
		psmt.setString(1, pcode);
		rowCount = psmt.executeUpdate();
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rowCount;
}
}
