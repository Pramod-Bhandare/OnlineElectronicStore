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
CustomerBean cb = (CustomerBean) session.getAttribute("CustomerBean");
double price = (double) request.getAttribute("pprice");

int qty = (int) request.getAttribute("qty");

double totleCharge = price * qty;
out.println("Hello "+cb.getC_fname()+"<br><br>");
out.println("your Totle Charge Amount : "+totleCharge+"<br><br>");
out.println("Your Order is placed Successfully!!!<br><br>");



%>
</h1>
</center>
</body>
</html>