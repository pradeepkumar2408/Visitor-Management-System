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
		<p>Purpose : <input type = "text" name = "purpose"></p>
		<p>Visit date : <input type = "date" name = "date"></p>
		<p>Contact No : <input type = "number" name = "contactNo"></p>
		<p>Remarks : <input type = "text" name = "remarks"></p>
		<button type = "submit">Add</button>
		<input type="hidden" name="operation" value="newRecord">
	</form>
</body>
</html>