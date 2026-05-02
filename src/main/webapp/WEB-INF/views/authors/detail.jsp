<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${author.name} - Library Management</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f2f5; color: #333; }
        nav { background: #2c3e50; padding: 14px 30px; display: flex; justify-content: space-between; }
        nav .brand { color: #fff; font-size: 1.4rem; font-weight: bold; text-decoration: none; }
        nav a { color: #ecf0f1; text-decoration: none; margin-left: 20px; }
        .container { max-width: 700px; margin: 40px auto; padding: 0 20px; }
        .card { background: white; border-radius: 8px; padding: 32px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { margin-bottom: 24px; color: #2c3e50; }
        h3 { margin: 20px 0 12px; color: #2c3e50; }
        .field { margin-bottom: 12px; display: flex; }
        .field-label { font-weight: 600; width: 160px; color: #555; }
        table { width: 100%; border-collapse: collapse; margin-top: 8px; }
        th, td { padding: 9px 12px; text-align: left; border-bottom: 1px solid #eee; font-size: 0.9rem; }
        thead { background: #ecf0f1; }
        .btn { display: inline-block; padding: 9px 18px; border-radius: 4px; text-decoration: none; font-size: 0.9rem; }
        .btn-warning { background: #f39c12; color: white; }
        .btn-secondary { background: #95a5a6; color: white; margin-left: 10px; }
    </style>
</head>
<body>
<nav>
    <a href="/" class="brand">📚 Library Management</a>
    <div><a href="/books">Books</a><a href="/authors">Authors</a></div>
</nav>
<div class="container">
    <div class="card">
        <h1>✍️ ${author.name}</h1>
        <div class="field"><span class="field-label">Nationality:</span><span>${author.nationality}</span></div>
        <div class="field"><span class="field-label">Birth Year:</span><span>${author.birthYear}</span></div>
        <div class="field"><span class="field-label">Biography:</span><span>${author.biography}</span></div>

        <h3>Books by this Author (${author.books.size()})</h3>
        <table>
            <thead><tr><th>Title</th><th>Genre</th><th>Year</th><th>Copies</th></tr></thead>
            <tbody>
                <c:forEach var="book" items="${author.books}">
                    <tr>
                        <td><a href="/books/${book.id}">${book.title}</a></td>
                        <td>${book.genre}</td>
                        <td>${book.publicationYear}</td>
                        <td>${book.availableCopies}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty author.books}">
                    <tr><td colspan="4" style="color:#999;text-align:center;">No books yet.</td></tr>
                </c:if>
            </tbody>
        </table>
        <br>
        <a href="/authors/edit/${author.id}" class="btn btn-warning">Edit Author</a>
        <a href="/authors" class="btn btn-secondary">Back to List</a>
    </div>
</div>
</body>
</html>
