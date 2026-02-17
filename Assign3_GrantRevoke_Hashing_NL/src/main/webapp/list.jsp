<%@ page import="java.util.*,model.StudentUser" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>List</title></head>
<body>
<h2>Users in DB</h2>

<table border="1" cellpadding="6">
<tr>
  <th>ID</th><th>Username</th><th>Password Hash</th><th>Mobile</th><th>Email</th>
</tr>

<%
List<StudentUser> users = (List<StudentUser>) request.getAttribute("users");
if (users != null) {
  for (StudentUser u : users) {
%>
<tr>
  <td><%= u.getId() %></td>
  <td><%= u.getUsername() %></td>
  <td style="font-family:monospace;"><%= u.getPasswordHash() %></td>
  <td><%= u.getMobile() %></td>
  <td><%= u.getEmail() %></td>
</tr>
<%
  }
}
%>
</table>

<p><a href="register.jsp">Back to Register</a></p>
</body>
</html>
