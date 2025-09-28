<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 29/09/2025
  Time: 1:57 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<a href="${pageContext.request.contextPath}/departments?action=add">them phong ban</a>
  <table>
    <thead>
      <tr>
        <th>id</th>
        <th>ten</th>
        <th>thao tac</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="dep" items="${departments}">
        <tr>
          <td>${dep.id}</td>
          <td>${dep.name}</td>
          <td>
            <a href="${pageContext.request.contextPath}/departments?action=update&id=${dep.id}">sua</a>
            <a href="${pageContext.request.contextPath}/departments?action=delete&id=${dep.id}">xoa</a>
            <a href="${pageContext.request.contextPath}/employees?action=list&id=${dep.id}">nhan vien</a>

          </td>
        </tr>
      </c:forEach>
    </tbody>
  </table>
</body>
</html>
