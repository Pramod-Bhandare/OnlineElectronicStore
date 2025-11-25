<%@page import="com.pack1.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="addProductJSP.css">

</head>
<body>
<center>
<h1>
<%
AdminBean abean = (AdminBean) session.getAttribute("AdminBean");
String data = (String) request.getAttribute("msg");
out.println(data + "Mr. "+abean.getA_fname()+"<br><br>");
%>
<div class ="navbar">
<a href ="AddProduct.html"> Add Product </a><br><br>
<a href ="view1"> View Product </a><br><br>
<a href ="logout"> Logout</a><br><br>
</div>
</h1>
</center>
</body>
</html>