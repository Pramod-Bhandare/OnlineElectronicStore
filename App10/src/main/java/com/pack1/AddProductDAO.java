package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddProductDAO {
public int insertProduct(ProductBean pb)throws Exception {
	int rowCount = 0;
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("INSERT INTO PRODUCT VALUES(?, ?, ?, ?, ?)");
		psmt.setString(1, pb.getP_code());
		psmt.setString(2, pb.getP_name());
		psmt.setString(3, pb.getP_company());
		psmt.setString(4, pb.getP_price());
		psmt.setString(5, pb.getP_qty());
		rowCount = psmt.executeUpdate();
	}catch(Exception e) {
//		e.printStackTrace();
		throw e;
	}
	return rowCount ;
}
}
