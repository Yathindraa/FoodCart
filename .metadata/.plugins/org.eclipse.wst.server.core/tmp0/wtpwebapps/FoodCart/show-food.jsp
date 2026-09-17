<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu</title>
</head>
<body>
<h2 align='center'> Menu </h2>
<table border = "1" cellpadding = "20px" align='center' bordercolor='red'>
<tr>
<th colspan="3" style="background-color: lightgreen;">Veg Items</th>
</tr>
<tr>
<th colspan="2">Items</th>
<th>Price</th>
<c:forEach var="items" items="${vegItems}" varStatus="status">
<tr>
<td>${status.count}</td>
<td> ${items.item} </td>
<td> ₹ ${items.price} </td>
</tr>
</c:forEach>
<tr>
<th colspan="3" style="background-color: lightcoral;">Non Veg</th>
</tr>
<tr>
<th colspan="2">Items</th>
<th>Price</th>
<c:forEach var="items" items="${nonVegItems}" varStatus="status">
<tr>
<td>${status.count}</td>
<td> ${items.item} </td>
<td> ₹ ${items.price} </td>
</tr>
</c:forEach>
<tr>
<tr>
<th colspan="3" style="background-color: lightyellow;">Chinese</th>
</tr>
<tr>
<th colspan="2">Items</th>
<th>Price</th>
<c:forEach var="items" items="${chineseItems}" varStatus="status">
<tr>
<td>${status.count}</td>
<td> ${items.item} </td>
<td> ₹ ${items.price} </td>
</tr>
</c:forEach>
<tr>
<tr>
<th colspan="3" style="background-color: lightblue;">Bevarages</th>
</tr>
<tr>
<th colspan="2">Items</th>
<th>Price</th>
<c:forEach var="items" items="${beverageItems}" varStatus="status">
<tr>
<td>${status.count}</td>
<td> ${items.item} </td>
<td> ₹ ${items.price} </td>
</tr>
</c:forEach>
<tr>
</table>
</body>
</html>