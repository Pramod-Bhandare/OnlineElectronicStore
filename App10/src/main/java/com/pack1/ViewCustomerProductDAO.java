package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewCustomerProductDAO {
ArrayList<ProductBean> al = new ArrayList<ProductBean>();
public ArrayList<ProductBean> viewProduct() {
	try {
		Connection con = DBConnect.connect();
		PreparedStatement psmt = con.prepareStatement("SELECT * FROM PRODUCT");
		ResultSet rs = psmt.executeQuery();
		while(rs.next()) {
			ProductBean pb1 = new ProductBean();
			pb1.setP_code(rs.getString(1));
			pb1.setP_name(rs.getString(2));
			pb1.setP_company(rs.getString(3));
			pb1.setP_price(rs.getString(4));
			pb1.setP_qty(rs.getString(5));
			al.add(pb1);
			
		}
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return al;
}
}
