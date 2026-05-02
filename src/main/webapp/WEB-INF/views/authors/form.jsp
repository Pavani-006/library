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
        nav { background: #2c3e50; padding: 14px 30px; display: flex; justify-content: space-between; }
        nav .brand { color: #fff; font-size: 1.4rem; font-weight: bold; text-decoration: none; }
        nav a { color: #ecf0f1; text-decoration: none; margin-left: 20px; }
        .container { max-width: 640px; margin: 40px auto; padding: 0 20px; }
        .card { background: white; border-radius: 8px; padding: 32px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { margin-bottom: 24px; color: #2c3e50; }
        .form-group { margin-bottom: 18px; }
        label { display: block; margin-bottom: 6px; font-weight: 600; font-size: 0.9rem; color: #555; }
        input, textarea { width: 100%; padding: 10px 12px; border: 1px solid #ddd; border-radius: 4px; font-size: 1rem; }
        input:focus, textarea:focus { outline: none; border-color: #3498db; }
        .error { color: #e74c3c; font-size: 0.82rem; margin-top: 4px; }
        .btn { display: inline-block; padding: 10px 20px; border-radius: 4px; text-decoration: none; cursor: pointer; border: none; font-size: 1rem; }
        .btn-primary { background: #3498db; color: white; }
        .btn-secondary { background: #95a5a6; color: white; margin-left: 10px; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; padding: 12px; border-radius: 4px; margin-bottom: 20px; }
    </style>
</head>
<body>
<nav>
    <a href="/" class="brand">📚 Library Management</a>
    <div><a href="/books">Books</a><a href="/authors">Authors</a></div>
</nav>
<div class="container">
    <div class="card">
        <h1>${pageTitle}</h1>

        <c:if test="${not empty errorMessage}">
            <div class="alert-danger">${errorMessage}</div>
        </c:if>

        <c:choose>
            <c:when test="${author.id != null}">
                <c:set var="actionUrl" value="/authors/update/${author.id}" />
            </c:when>
            <c:otherwise>
                <c:set var="actionUrl" value="/authors/save" />
            </c:otherwise>
        </c:choose>

        <form:form modelAttribute="author" action="${actionUrl}" method="post">
            <div class="form-group">
                <label>Name *</label>
                <form:input path="name" placeholder="Author full name" />
                <form:errors path="name" cssClass="error" />
            </div>
            <div class="form-group">
                <label>Nationality *</label>
                <form:input path="nationality" placeholder="e.g. British, American" />
                <form:errors path="nationality" cssClass="error" />
            </div>
            <div class="form-group">
                <label>Birth Year</label>
                <form:input path="birthYear" type="number" placeholder="e.g. 1965" />
                <form:errors path="birthYear" cssClass="error" />
            </div>
            <div class="form-group">
                <label>Biography</label>
                <form:textarea path="biography" rows="4" placeholder="Short biography..." />
                <form:errors path="biography" cssClass="error" />
            </div>
            <div>
                <button type="submit" class="btn btn-primary">Save Author</button>
                <a href="/authors" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>
</body>
</html>
