<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 29/09/2025
  Time: 12:41 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form method="post" action="${pageContext.request.contextPath}/employees">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="id" value="${employee.id}">
    <label>ten</label><br>
    <input type="text" name="name" value="${employee.name}">
    <br>
    <label>phong ban</label><br>
    <input type="text" name="departmentId" value="${employee.departmentId}">
    <br>
    <label>luong</label><br>
    <input type="text" name="salary" value="${employee.salary}">

    <br>
    <button type="submit">them</button>
</form>
</body>
</html>
