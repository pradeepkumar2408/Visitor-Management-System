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
	<button type = "submit"> view All visitors</button>
	<input type="hidden" name="operation" value="viewAllRecords">
	</form>
</body>
</html>