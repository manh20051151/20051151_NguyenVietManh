<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 28/09/2025
  Time: 11:42 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%--<form method="get" action="${pageContext.request.contextPath}/employees">--%>
<%--    <input type="hidden" name="action" value="timkiem">--%>
<%--    <label>tu</label>--%>
<%--    <input type="number" name="min">--%>
<%--    <label>den</label>--%>
<%--    <input type="number" name="max">--%>
<%--    <button type="submit">tim kiem</button>--%>
<%--</form>--%>


<form method="get" action="${pageContext.request.contextPath}/employees">
    <input type="hidden" name="action" value="timkiemLike">
    <label>tim kiem ten</label>
    <input type="text" name="keyword">
    <button type="submit">tim kiem</button>
</form>
<a href="${pageContext.request.contextPath}/employees?action=add">them nhan vien</a>
    <table>
        <thead>
            <tr>
                <th>id</th>
                <th>name</th>
                <th>phong ban</th>
                <th>luong</th>
                <th>thao tac</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="emp" items="${employees}">
                <tr>
                    <td>${emp.id}</td>
                    <td>${emp.name}</td>
                    <td>${emp.departmentId}</td>
                    <td> <fmt:formatNumber value="${emp.salary}"></fmt:formatNumber></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/employees?action=update&id=${emp.id}">sua</a>
                        <a href="${pageContext.request.contextPath}/employees?action=delete&id=${emp.id}"> xoa</a>
                    </td>
                </tr>
            </c:forEach>

        </tbody>
    </table>
</body>
</html>
