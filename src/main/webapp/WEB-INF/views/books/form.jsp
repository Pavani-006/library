<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${pageTitle} - Library Management</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f2f5; color: #333; }
        nav { background: #2c3e50; padding: 14px 30px; display: flex; justify-content: space-between; align-items: center; }
        nav .brand { color: #fff; font-size: 1.4rem; font-weight: bold; text-decoration: none; }
        nav a { color: #ecf0f1; text-decoration: none; margin-left: 20px; }
        .container { max-width: 640px; margin: 40px auto; padding: 0 20px; }
        .card { background: white; border-radius: 8px; padding: 32px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { margin-bottom: 24px; color: #2c3e50; }
        .form-group { margin-bottom: 18px; }
        label { display: block; margin-bottom: 6px; font-weight: 600; font-size: 0.9rem; color: #555; }
        input, select, textarea { width: 100%; padding: 10px 12px; border: 1px solid #ddd; border-radius: 4px; font-size: 1rem; }
        input:focus, select:focus { outline: none; border-color: #3498db; }
        .error { color: #e74c3c; font-size: 0.82rem; margin-top: 4px; }
        .btn { display: inline-block; padding: 10px 20px; border-radius: 4px; text-decoration: none; cursor: pointer; border: none; font-size: 1rem; }
        .btn-primary { background: #3498db; color: white; }
        .btn-secondary { background: #95a5a6; color: white; margin-left: 10px; }
        .alert { padding: 12px 16px; border-radius: 4px; margin-bottom: 20px; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    </style>
</head>
<body>
<nav>
    <a href="/" class="brand">📚 Library Management</a>
    <div>
        <a href="/books">Books</a>
        <a href="/authors">Authors</a>
    </div>
</nav>
<div class="container">
    <div class="card">
        <h1>${pageTitle}</h1>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>

        <c:choose>
            <c:when test="${book.id != null}">
                <c:set var="actionUrl" value="/books/update/${book.id}" />
            </c:when>
            <c:otherwise>
                <c:set var="actionUrl" value="/books/save" />
            </c:otherwise>
        </c:choose>

        <form:form modelAttribute="book" action="${actionUrl}" method="post">
            <div class="form-group">
                <label>Title *</label>
                <form:input path="title" placeholder="Enter book title" />
                <form:errors path="title" cssClass="error" />
            </div>
            <div class="form-group">
                <label>Genre *</label>
                <form:input path="genre" placeholder="e.g. Fiction, Mystery, Science" />
                <form:errors path="genre" cssClass="error" />
            </div>
            <div class="form-group">
                <label>Publication Year *</label>
                <form:input path="publicationYear" type="number" placeholder="e.g. 2023" />
                <form:errors path="publicationYear" cssClass="error" />
            </div>
            <div class="form-group">
                <label>ISBN</label>
                <form:input path="isbn" placeholder="e.g. 978-0000000000" />
                <form:errors path="isbn" cssClass="error" />
            </div>
            <div class="form-group">
                <label>Available Copies</label>
                <form:input path="availableCopies" type="number" placeholder="1" />
                <form:errors path="availableCopies" cssClass="error" />
            </div>
            <div class="form-group">
                <label>Author *</label>
                <select name="authorId" required>
                    <option value="">-- Select Author --</option>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}"
                            <c:if test="${author.id == selectedAuthorId}">selected</c:if>
                            <c:if test="${book.author != null and book.author.id == author.id}">selected</c:if>
                        >${author.name}</option>
                    </c:forEach>
                </select>
            </div>
            <div>
                <button type="submit" class="btn btn-primary">Save Book</button>
                <a href="/books" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>
</body>
</html>
