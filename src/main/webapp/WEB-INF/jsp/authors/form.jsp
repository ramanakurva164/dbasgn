<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<c:set var="navAuthors" value="active"/>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>New author</title>
</head>
<body>
<div class="shell">
  <%@ include file="../_header.jspf" %>
  <div class="card">
    <h1>New author</h1>
    <p class="lead">Create a new author record.</p>
    <form:form modelAttribute="author" method="post" cssClass="form-grid" action="${pageContext.request.contextPath}/authors">
      <div>
        <label for="name">Name</label>
        <form:input path="name" id="name" type="text"/>
        <form:errors path="name" cssClass="error"/>
      </div>
      <div>
        <label for="email">Email</label>
        <form:input path="email" id="email" type="email"/>
        <form:errors path="email" cssClass="error"/>
      </div>
      <div class="actions">
        <button class="btn primary" type="submit">Save</button>
        <a class="btn" href="${pageContext.request.contextPath}/authors">Cancel</a>
      </div>
    </form:form>
  </div>
</div>
</body>
</html>
