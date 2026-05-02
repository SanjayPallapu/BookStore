<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books - Bookstore Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-inner">
            <a href="${pageContext.request.contextPath}/" class="navbar-brand">
                <span class="icon">📚</span> Bookstore Manager
            </a>
            <ul class="nav-links">
                <li><a href="${pageContext.request.contextPath}/">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
                <li><a href="${pageContext.request.contextPath}/books" class="active">Books</a></li>
                <li><a href="${pageContext.request.contextPath}/authors/with-books">Join Results</a></li>
            </ul>
        </div>
    </nav>

    <div class="container">
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">✅ ${successMessage}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">❌ ${errorMessage}</div>
        </c:if>

        <div class="page-header">
            <h1>📖 Books</h1>
            <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">+ Add Book</a>
        </div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Title</th>
                        <th>ISBN</th>
                        <th>Price</th>
                        <th>Year</th>
                        <th>Author</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="book" items="${books}">
                        <tr>
                            <td><span class="badge badge-primary">#${book.id}</span></td>
                            <td>${book.title}</td>
                            <td><code style="color: var(--secondary); font-size: 0.85rem;">${book.isbn}</code></td>
                            <td><span class="badge badge-success">$${book.price}</span></td>
                            <td>${book.publishedYear}</td>
                            <td>${book.author.name}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/books/edit/${book.id}" class="btn btn-warning">Edit</a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty books}">
                        <tr><td colspan="7" style="text-align:center; color: var(--text-muted); padding: 2rem;">No books found.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
