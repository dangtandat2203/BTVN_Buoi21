<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Management</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<form action="product" method="post">
	<h1>QUẢN LÝ SẢN PHẨM</h1>
	<h4>Tên sản phẩm</h4>
	<input type="text" name="tenSanPham">
	<h4>Số lượng</h4>
	<input type="number" name="soLuong">
	<h4>Giá bán</h4>
	<input type="text" name="giaBan"><br/>
	<button type="submit">Lưu lại</button><br/>
	<table>
		<tr>
			<th>STT</th>
			<th>Tên sản phẩm</th>
			<th>Số lượng </th>
			<th>Giá bán</th>
		</tr>	
		<c:forEach items="${listProduct}" var="item" varStatus="loop">
		<tr>
			<td>${loop.index + 1}</td>
			<td>${item.tenSanPham}</td>
			<td>${item.soLuong}</td>
			<td>${item.giaBan}</td>
		</tr>
		</c:forEach>
		
	
	</table>
</form>
</body>
</html>