<%@page import="com.pack1.ProductBean"%>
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
ProductBean bean = (ProductBean) session.getAttribute("ProductBean");
out.println("<i>Product Code : </i>"+ bean.getP_code()+" <br>");
out.println("<i>Product Name : </i>"+ bean.getP_name()+" <br>");
out.println("<i>Product Code : </i>"+ bean.getP_company()+" <br>");
out.println("<i>Product Code : </i>"+ bean.getP_price()+" <br>");
out.println("<i>Product Code : </i>"+ bean.getP_qty()+" <br>");
%>
<form action ="productBuy" method = "post">
Enter Quantity : <input type ="text" name ="pqty"><br><br>
<input type ="hidden" name = "pcode" value="<%=bean.getP_code()%>">
<input type ="hidden" name = "pprice" value="<%=bean.getP_price()%>">
<input type ="submit" value="Buy">

</form>
</h1>
</center>
</body>
</html>