<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Authors with Books - Bookstore Management</title>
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
                <a href="${pageContext.request.contextPath}/books/with-authors" class="btn btn-secondary">View Books → Authors</a>
            </div>
        </div>

        <div class="alert alert-success" style="background: rgba(99, 102, 241, 0.1); border-color: rgba(99, 102, 241, 0.3); color: var(--primary-light);">
            📊 Custom JPQL Query: <code style="background: rgba(0,0,0,0.3); padding: 2px 8px; border-radius: 4px;">SELECT DISTINCT a FROM Author a INNER JOIN a.books b</code>
        </div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>Author ID</th>
                        <th>Author Name</th>
                        <th>Email</th>
                        <th>Nationality</th>
                        <th>Number of Books</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="author" items="${authors}">
                        <tr>
                            <td><span class="badge badge-primary">#${author.id}</span></td>
                            <td>${author.name}</td>
                            <td>${author.email}</td>
                            <td>${author.nationality}</td>
                            <td><span class="badge badge-success">${author.books.size()} books</span></td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty authors}">
                        <tr><td colspan="5" style="text-align:center; color: var(--text-muted); padding: 2rem;">No results found.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
