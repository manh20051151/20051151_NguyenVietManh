<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 29/09/2025
  Time: 3:09 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <form method="post" action="${pageContext.request.contextPath}/departments">
    <input type="hidden" name="action" value="add">
    <label>ten</label><br>
    <input type="text" name="name">
    <br>
    <button type="submit">them</button>
  </form>
</body>
</html>
