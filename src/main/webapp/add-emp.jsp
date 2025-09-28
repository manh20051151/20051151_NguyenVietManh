<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 29/09/2025
  Time: 12:12 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <form method="post" action="${pageContext.request.contextPath}/employees">
    <input type="hidden" name="action" value="add">
    <label>ten</label><br>
    <input type="text" name="name">
    <br>
    <label>phong ban</label><br>
<%--    <input type="text" name="departmentId">--%>
    <select name="departmentId">
      <c:forEach var="dep" items="${departments}">
        <option value="${dep.id}">${dep.name}</option>
      </c:forEach>
    </select>
    <br>
    <label>luong</label><br>
    <input type="text" name="salary">

    <br>
    <button type="submit">them</button>
  </form>
</body>
</html>
