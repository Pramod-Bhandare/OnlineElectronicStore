<%@page import="com.pack1.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="AdminHome.css">

</head>
<body>
<center>
<h1>
<%
AdminBean ab = (AdminBean)session.getAttribute("AdminBean");
out.println("Welcome Mr : "+ab.getA_fname()+"!!<br><br>");
%>
<div class = "manu">
<a href ="AddProduct.html"> Add Product </a>
<a href ="view1"> View Product </a>
<a href ="logout"> Logout</a>
</div>
</h1>
</center>

</body>
</html>