<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 29/09/2025
  Time: 3:42 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <form method="post" action="${pageContext.request.contextPath}/departments">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="id" value="${department.id}">
    <label>ten</label><br>
    <input type="text" name="name" value="${department.name}">
    <button type="submit">cap nhat</button>
  </form>
</body>
</html>
