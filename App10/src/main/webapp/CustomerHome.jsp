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
CustomerBean cb =(CustomerBean) session.getAttribute("CustomerBean");
out.println("Welcome Mr : "+cb.getC_fname()+"!!<br><br>");
%>

<a href ="viewProduct"> View Product </a><br><br>
<a href ="logout"> Logout</a><br><br>
</h1>
</center>
</body>
</html>