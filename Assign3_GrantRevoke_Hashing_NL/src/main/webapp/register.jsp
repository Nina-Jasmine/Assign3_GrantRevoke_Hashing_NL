<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Registration</title></head>
<body>
<h2>Registration Page</h2>

<% String err = (String) request.getAttribute("error"); %>
<% if (err != null) { %>
  <p style="color:red;"><%= err %></p>
<% } %>

<form method="post" action="register">
  UserName: <input type="text" name="username"><br><br>
  Password: <input type="password" name="password"><br><br>
  Mobile Number: <input type="text" name="mobile"><br><br>
  Email Id: <input type="text" name="email"><br><br>
  <button type="submit">Submit</button>
</form>

<p><a href="list">View All</a></p>
</body>
</html>
