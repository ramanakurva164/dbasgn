<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="navBooks" value="active"/>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Books</title>
</head>
<body>
<div class="shell">
  <%@ include file="../_header.jspf" %>
  <div class="card">
    <h1>Books</h1>
    <p class="lead">All books with their linked author (lazy association resolved in the view).</p>
    <c:if test="${not empty message}">
      <div class="flash ok">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
      <div class="flash err">${error}</div>
    </c:if>
    <div class="toolbar">
      <a class="btn primary" href="${pageContext.request.contextPath}/books/new">Add book</a>
    </div>
    <table class="data">
      <thead>
      <tr>
        <th>ID</th>
        <th>Title</th>
        <th>ISBN</th>
        <th>Price</th>
        <th>Author</th>
        <th></th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="b" items="${books}">
        <tr>
          <td>${b.id}</td>
          <td>${b.title}</td>
          <td><code>${b.isbn}</code></td>
          <td><fmt:formatNumber value="${b.price}" type="currency" currencySymbol="$"/></td>
          <td>${b.author.name}</td>
          <td class="actions">
            <a class="btn ghost" href="${pageContext.request.contextPath}/books/${b.id}/edit">Edit</a>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>
</div>
</body>
</html>
