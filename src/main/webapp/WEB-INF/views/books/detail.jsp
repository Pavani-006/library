<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${book.title} - Library Management</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f2f5; color: #333; }
        nav { background: #2c3e50; padding: 14px 30px; display: flex; justify-content: space-between; }
        nav .brand { color: #fff; font-size: 1.4rem; font-weight: bold; text-decoration: none; }
        nav a { color: #ecf0f1; text-decoration: none; margin-left: 20px; }
        .container { max-width: 640px; margin: 40px auto; padding: 0 20px; }
        .card { background: white; border-radius: 8px; padding: 32px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { margin-bottom: 24px; color: #2c3e50; }
        .field { margin-bottom: 14px; display: flex; }
        .field-label { font-weight: 600; width: 160px; color: #555; }
        .field-value { color: #333; }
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
        <h1>📖 ${book.title}</h1>
        <div class="field"><span class="field-label">Genre:</span><span class="field-value">${book.genre}</span></div>
        <div class="field"><span class="field-label">Publication Year:</span><span class="field-value">${book.publicationYear}</span></div>
        <div class="field"><span class="field-label">ISBN:</span><span class="field-value">${book.isbn}</span></div>
        <div class="field"><span class="field-label">Available Copies:</span><span class="field-value">${book.availableCopies}</span></div>
        <div class="field"><span class="field-label">Author:</span><span class="field-value">${book.author.name}</span></div>
        <div class="field"><span class="field-label">Author Nationality:</span><span class="field-value">${book.author.nationality}</span></div>
        <br>
        <a href="/books/edit/${book.id}" class="btn btn-warning">Edit Book</a>
        <a href="/books" class="btn btn-secondary">Back to List</a>
    </div>
</div>
</body>
</html>
