<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="navBooks" value="active"/>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Edit book</title>
</head>
<body>
<div class="shell">
  <%@ include file="../_header.jspf" %>
  <div class="card">
    <h1>Edit book</h1>
    <p class="lead">Update book #${book.id}.</p>
    <c:if test="${not empty error}">
      <div class="flash err">${error}</div>
    </c:if>
    <form class="form-grid" method="post" action="${pageContext.request.contextPath}/books/${book.id}">
      <div>
        <label for="title">Title</label>
        <input id="title" name="title" type="text" required value="${book.title}">
      </div>
      <div>
        <label for="isbn">ISBN</label>
        <input id="isbn" name="isbn" type="text" required maxlength="32" value="${book.isbn}">
      </div>
      <div>
        <label for="price">Price</label>
        <input id="price" name="price" type="text" required value="${book.price}">
      </div>
      <div>
        <label for="authorId">Author</label>
        <select id="authorId" name="authorId" required>
          <c:forEach var="a" items="${authors}">
            <option value="${a.id}" ${a.id == book.author.id ? 'selected' : ''}>${a.name}</option>
          </c:forEach>
        </select>
      </div>
      <div class="actions">
        <button class="btn primary" type="submit">Update</button>
        <a class="btn" href="${pageContext.request.contextPath}/books">Cancel</a>
      </div>
    </form>
  </div>
</div>
</body>
</html>
