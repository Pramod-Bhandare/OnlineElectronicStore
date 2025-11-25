package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProductDAO {
public int updateproduct(ProductBean pb) {
	int rowCount = 0;
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("UPDATE PRODUCT SET PPRICE =?, PQTY = ? WHERE PCODE = ? ");
		psmt.setString(1, pb.getP_price());
		psmt.setString(2, pb.getP_qty());
		psmt.setString(3, pb.getP_code());
		rowCount = psmt.executeUpdate();
	
		
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rowCount;
}
}
