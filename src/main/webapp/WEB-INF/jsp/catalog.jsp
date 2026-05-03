<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="navCatalog" value="active"/>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Catalog · Inner join</title>
</head>
<body>
<div class="shell">
  <%@ include file="_header.jspf" %>
  <div class="card">
    <h1>Catalog</h1>
    <p class="lead">Books with authors from a single JPQL inner join query.</p>
    <c:if test="${not empty message}">
      <div class="flash ok">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
      <div class="flash err">${error}</div>
    </c:if>
    <table class="data">
      <thead>
      <tr>
        <th>Book</th>
        <th>ISBN</th>
        <th>Price</th>
        <th>Author</th>
        <th>Author email</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="r" items="${rows}">
        <tr>
          <td>${r.bookTitle}</td>
          <td><code>${r.isbn}</code></td>
          <td><fmt:formatNumber value="${r.price}" type="currency" currencySymbol="$"/></td>
          <td>${r.authorName}</td>
          <td class="muted">${r.authorEmail}</td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>
</div>
</body>
</html>
