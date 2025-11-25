<%@page import="java.util.Iterator"%>
<%@page import="com.pack1.ProductBean"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.pack1.CustomerBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
<h1>
<%
CustomerBean cbean =(CustomerBean) session.getAttribute("CustomerBean");
ArrayList<ProductBean> al =(ArrayList<ProductBean>) session.getAttribute("ProductList");
out.println("Hello "+cbean.getC_fname()+" These are your Product Details!!! <br><br>");

if(al.size()==0){
	out.println("Product NOT Available In Product Store!!");
}else{
	Iterator<ProductBean> i = al.iterator();
	while(i.hasNext()){
		ProductBean pb = i.next();
		out.println(pb.getP_code()+" "+pb.getP_name()+" "+pb.getP_company()+" "+pb.getP_price()+" "+pb.getP_qty()+" "
				+"<a href='buy?pcode="+pb.getP_code()+"'>Buy</a>"+"<br><br>");
	}
}
%>
</h1>
</center>
</body>
</html>