<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Entity.AppUser" %>

<html>
<head>
    <title>Registration Success</title>
</head>
<body>

<%
AppUser user = (AppUser) request.getAttribute("user");
%>

<h2>User Registered Successfully!</h2>

<p><strong>ID:</strong> <%= user.getId() %></p>
<p><strong>Username:</strong> <%= user.getUsername() %></p>
<p><strong>Password:</strong> <%= user.getPassword() %></p>

</body>
</html>
