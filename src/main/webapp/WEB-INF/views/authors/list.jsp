<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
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
        nav a { color: #ecf0f1; text-decoration: none; margin-left: 20px; font-size: 0.95rem; }
        .container { max-width: 1100px; margin: 30px auto; padding: 0 20px; }
        h1 { margin-bottom: 20px; color: #2c3e50; }
        .btn { display: inline-block; padding: 8px 16px; border-radius: 4px; text-decoration: none; font-size: 0.9rem; cursor: pointer; border: none; }
        .btn-primary { background: #3498db; color: white; }
        .btn-success { background: #27ae60; color: white; }
        .btn-warning { background: #f39c12; color: white; }
        .btn-sm { padding: 4px 10px; font-size: 0.82rem; }
        .alert { padding: 12px 16px; border-radius: 4px; margin-bottom: 20px; }
        .alert-success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        table { width: 100%; border-collapse: collapse; background: white; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 8px rgba(0,0,0,0.08); }
        thead { background: #2c3e50; color: white; }
        th, td { padding: 12px 16px; text-align: left; border-bottom: 1px solid #eee; }
        tr:hover { background: #f8f9fa; }
    </style>
</head>
<body>
<nav>
    <a href="/" class="brand">📚 Library Management</a>
    <div>
        <a href="/books">Books</a>
        <a href="/authors">Authors</a>
        <a href="/h2-console" target="_blank">H2 Console</a>
    </div>
</nav>
<div class="container">
    <h1>✍️ ${pageTitle}</h1>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <div style="margin-bottom:16px; display:flex; justify-content:space-between; align-items:center;">
        <span style="color:#666;">Total: <strong>${authors.size()}</strong> authors</span>
        <a href="/authors/new" class="btn btn-success">+ Add New Author</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>#</th>
                <th>Name</th>
                <th>Nationality</th>
                <th>Birth Year</th>
                <th>Books</th>
                <th>Biography</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="author" items="${authors}" varStatus="status">
                <tr>
                    <td>${status.count}</td>
                    <td><strong>${author.name}</strong></td>
                    <td>${author.nationality}</td>
                    <td>${author.birthYear}</td>
                    <td>${author.books.size()}</td>
                    <td style="max-width:200px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;">${author.biography}</td>
                    <td>
                        <a href="/authors/${author.id}" class="btn btn-primary btn-sm">View</a>
                        <a href="/authors/edit/${author.id}" class="btn btn-warning btn-sm">Edit</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty authors}">
                <tr><td colspan="7" style="text-align:center;color:#999;padding:30px;">No authors found. <a href="/authors/new">Add one!</a></td></tr>
            </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
