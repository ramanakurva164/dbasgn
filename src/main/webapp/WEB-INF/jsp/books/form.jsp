<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="navBooks" value="active"/>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>New book</title>
</head>
<body>
<div class="shell">
  <%@ include file="../_header.jspf" %>
  <div class="card">
    <h1>New book</h1>
    <p class="lead">Create a book and assign it to an author.</p>
    <c:if test="${not empty error}">
      <div class="flash err">${error}</div>
    </c:if>
    <form class="form-grid" method="post" action="${pageContext.request.contextPath}/books">
      <div>
        <label for="title">Title</label>
        <input id="title" name="title" type="text" required value="${title}">
      </div>
      <div>
        <label for="isbn">ISBN</label>
        <input id="isbn" name="isbn" type="text" required maxlength="32" value="${isbn}">
      </div>
      <div>
        <label for="price">Price</label>
        <input id="price" name="price" type="text" required inputmode="decimal" placeholder="19.99" value="${price}">
      </div>
      <div>
        <label for="authorId">Author</label>
        <select id="authorId" name="authorId" required>
          <option value="" disabled ${empty authorId ? 'selected' : ''}>Select author…</option>
          <c:forEach var="a" items="${authors}">
            <option value="${a.id}" ${authorId == a.id ? 'selected' : ''}>${a.name}</option>
          </c:forEach>
        </select>
      </div>
      <div class="actions">
        <button class="btn primary" type="submit">Save</button>
        <a class="btn" href="${pageContext.request.contextPath}/books">Cancel</a>
      </div>
    </form>
  </div>
</div>
</body>
</html>
