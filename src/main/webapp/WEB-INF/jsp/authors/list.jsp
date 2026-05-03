<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="navAuthors" value="active"/>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Authors</title>
</head>
<body>
<div class="shell">
  <%@ include file="../_header.jspf" %>
  <div class="card">
    <h1>Authors</h1>
    <p class="lead">All author records loaded from the service layer.</p>
    <c:if test="${not empty message}">
      <div class="flash ok">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
      <div class="flash err">${error}</div>
    </c:if>
    <div class="toolbar">
      <a class="btn primary" href="${pageContext.request.contextPath}/authors/new">Add author</a>
    </div>
    <table class="data">
      <thead>
      <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th></th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="a" items="${authors}">
        <tr>
          <td>${a.id}</td>
          <td>${a.name}</td>
          <td class="muted">${a.email}</td>
          <td class="actions">
            <a class="btn ghost" href="${pageContext.request.contextPath}/authors/${a.id}/edit">Edit</a>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>
</div>
</body>
</html>
