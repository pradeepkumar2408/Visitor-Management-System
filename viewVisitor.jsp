<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action = "MainServlet" method = "post">
		<p>Visitor Name : <input type = "text" name = "name"></p>
		<p>Visit Date : <input type = "date" name = "date"></p>
		<button type = "submit">View</button>
		<input type="hidden" name="operation" value="viewRecord">
	</form> 
</body>
</html>