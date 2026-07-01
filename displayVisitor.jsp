<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "com.wipro.visitor.bean.VisitorBean"%>
  
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%VisitorBean bean = (VisitorBean)request.getAttribute("bean"); 
		if(bean == null){
			%>
			<h1>No matching records exists! Please try again!</h1>
			<%
		}else{
			%>
			<table border = "1">
				<tr>
					<th>Visitor ID</th>
					<th>Visitor Name</th>
					<th>Purpose</th>
					<th>Visit Date</th>
					<th>Contact No</th>
					<th>Remarks</th>
				</tr>
				<tr>
					<td><%=bean.getVisitorId() %></td>
					<td><%=bean.getVisitorName() %></td>
					<td><%=bean.getPurpose() %></td>
					<td><%=bean.getVisitDate() %></td>
					<td><%=bean.getContactNo() %></td>
					<td><%=bean.getRemarks() %></td>
				</tr>		
			</table>
			<%
		}
	%>
</body>
</html>