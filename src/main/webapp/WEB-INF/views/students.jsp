<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="thanhdo.edu.Student" %>
 <%!
    // Ma hoa du lieu truoc khi chen vao HTML (demo nhap mon JSP)

%> 
<%
    List<Student> students = (List<Student>) request.getAttribute("students");
    Student editStudent = (Student) request.getAttribute("editStudent");
    String servletUrl = request.getContextPath() + "/StudentsServlet";
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý sinh viên bằng JSP</title>
    <style>
        body {font-family:Arial,sans-serif;max-width:950px;margin:35px auto;line-height:1.5}
        table {border-collapse:collapse;width:100%;margin-top:18px}
        th,td {border:1px solid #ccc;padding:9px;text-align:left}
        th {background:#eef3fa} input {padding:7px;margin:5px}
    </style>
</head>
<body>
    <h1>QUẢN LÝ SINH VIÊN – JSP</h1>
 <h2><%= editStudent == null ? "Thêm sinh viên" : "Sửa sinh viên" %></h2>
    <form method="post" action="<%= servletUrl %>">
        <input type="hidden" name="action"
               value="<%= editStudent == null ? "add" : "update" %>">
        <% if (editStudent != null) { %>
            <input type="hidden" name="id" value="<%= editStudent.getId() %>">
        <% } %>
        Họ tên: <input name="fullName" required maxlength="100"
                       value="<%= editStudent == null ? "" : (editStudent.getFullName()) %>">
        Email: <input type="email" name="email" required maxlength="150"
                      value="<%= editStudent == null ? "" : (editStudent.getEmail()) %>">
        <button type="submit"><%= editStudent == null ? "Thêm" : "Lưu sửa" %></button>
        <% if (editStudent != null) { %><a href="<%= servletUrl %>">Hủy</a><% } %>
    </form> 
    <h2>Danh sách sinh viên</h2>
    <table>
        <tr><th>ID</th><th>Họ tên</th><th>Email</th><th>Thao tác</th></tr>
        <% if (students != null) for (Student s : students) { %>
            <tr>
                <td><%= s.getId() %></td>
                <td><%=(s.getFullName()) %></td>
                <td><%=(s.getEmail()) %></td>
              <td>
                    <a href="<%= servletUrl %>?editId=<%= s.getId() %>">Sửa</a>
                    <form action="<%= servletUrl %>" method="post" style="display:inline">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= s.getId() %>">
                        <button onclick="return confirm('Xóa sinh viên này?')">Xóa</button>
                    </form>
                </td>
            </tr>
        <% } %>
    </table>
</body>
</html>
