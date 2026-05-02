<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books with Authors - Bookstore Management</title>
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
                <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
                <li><a href="${pageContext.request.contextPath}/authors/with-books" class="active">Join Results</a></li>
            </ul>
        </div>
    </nav>

    <div class="container">
        <div class="page-header">
            <h1>🔗 ${pageTitle}</h1>
            <div>
                <a href="${pageContext.request.contextPath}/authors/with-books" class="btn btn-secondary">View Authors → Books</a>
            </div>
        </div>

        <div class="alert alert-success" style="background: rgba(99, 102, 241, 0.1); border-color: rgba(99, 102, 241, 0.3); color: var(--primary-light);">
            📊 Custom JPQL Query: <code style="background: rgba(0,0,0,0.3); padding: 2px 8px; border-radius: 4px;">SELECT b FROM Book b INNER JOIN b.author a</code>
        </div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>Book ID</th>
                        <th>Title</th>
                        <th>ISBN</th>
                        <th>Price</th>
                        <th>Year</th>
                        <th>Author Name</th>
                        <th>Author Nationality</th>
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
                            <td>${book.author.nationality}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty books}">
                        <tr><td colspan="7" style="text-align:center; color: var(--text-muted); padding: 2rem;">No results found.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
