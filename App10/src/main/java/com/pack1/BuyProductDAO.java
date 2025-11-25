package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class BuyProductDAO {
	
public ProductBean BuyProduct(String pcode) {
	ProductBean bean = null;
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("SELECT * FROM PRODUCT WHERE PCODE = ? ");
		psmt.setString(1,pcode);
		ResultSet rs = psmt.executeQuery();
		if(rs.next()) {
			bean = new ProductBean();
			bean.setP_code(rs.getString(1));
			bean.setP_name(rs.getString(2));
			bean.setP_company(rs.getString(3));
			bean.setP_price(rs.getString(4));
			bean.setP_qty(rs.getString(5));
			
		}
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return bean;
}
}
