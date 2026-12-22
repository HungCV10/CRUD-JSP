<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="thanhdo.edu.Student"%>
<% 
    		List<Student> students = (List<Student>) request.getAttribute("students");
    		String servletUrl = request.getContextPath()+"/StudentsServlet";
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Danh sách sinh viên</h1>
	<table>
		<tr>
			<th>ID</th>
			<th>Họ tên</th>
			<th>Email</th>
			<th>Thao tác</th>
		</tr>
		<% if(students !=null)
	  for(Student s : students){
	  %>
		<tr>
			<td><%= s.getId() %></td>
			<td><%= s.getFullName()%></td>
			<td><%= s.getEmail() %></td>
			<td><form action="<%= servletUrl%>" method="post"
					style="display: inline;">
					<input type="hidden" , name="action" value="delete"> 
					<input
						type="hidden" , name="id" value="<%=s.getId() %>">
					<button onclick="return confirm('xoa sinh viên nay?')">Xóa</button>
				</form></td>
		</tr>
		<%} %>
	</table>


</body>
</html>