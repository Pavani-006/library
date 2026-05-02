<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - Library Management</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f2f5; color: #333; }
        nav { background: #2c3e50; padding: 14px 30px; display: flex; justify-content: space-between; align-items: center; }
        nav .brand { color: #fff; font-size: 1.4rem; font-weight: bold; text-decoration: none; }
        nav a { color: #ecf0f1; text-decoration: none; margin-left: 20px; font-size: 0.95rem; }
        nav a:hover { color: #3498db; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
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
        .badge { padding: 3px 8px; border-radius: 12px; font-size: 0.78rem; background: #e8f4fd; color: #2980b9; }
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
    <h1>📖 ${pageTitle}</h1>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <div style="margin-bottom:16px; display:flex; justify-content:space-between; align-items:center;">
        <span style="color:#666;">Total: <strong>${booksWithAuthors.size()}</strong> books</span>
        <a href="/books/new" class="btn btn-success">+ Add New Book</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>#</th>
                <th>Title</th>
                <th>Genre</th>
                <th>Year</th>
                <th>ISBN</th>
                <th>Author</th>
                <th>Nationality</th>
                <th>Copies</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="item" items="${booksWithAuthors}" varStatus="status">
                <tr>
                    <td>${status.count}</td>
                    <td><strong>${item.bookTitle}</strong></td>
                    <td><span class="badge">${item.genre}</span></td>
                    <td>${item.publicationYear}</td>
                    <td style="font-size:0.83rem;color:#666;">${item.isbn}</td>
                    <td>${item.authorName}</td>
                    <td>${item.nationality}</td>
                    <td>${item.availableCopies}</td>
                    <td>
                        <a href="/books/${item.bookId}" class="btn btn-primary btn-sm">View</a>
                        <a href="/books/edit/${item.bookId}" class="btn btn-warning btn-sm">Edit</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty booksWithAuthors}">
                <tr><td colspan="9" style="text-align:center;color:#999;padding:30px;">No books found. <a href="/books/new">Add one!</a></td></tr>
            </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
