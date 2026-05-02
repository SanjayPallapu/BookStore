<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bookstore Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-inner">
            <a href="${pageContext.request.contextPath}/" class="navbar-brand">
                <span class="icon">📚</span> Bookstore Manager
            </a>
            <ul class="nav-links">
                <li><a href="${pageContext.request.contextPath}/" class="active">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
                <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
                <li><a href="${pageContext.request.contextPath}/authors/with-books">Join Results</a></li>
            </ul>
        </div>
    </nav>

    <div class="container">
        <div class="hero">
            <h1>Bookstore Management System</h1>
            <p>A powerful Spring Boot MVC application for managing your book collection with full CRUD operations.</p>

            <div class="hero-cards">
                <a href="${pageContext.request.contextPath}/authors" class="hero-card">
                    <span class="icon">✍️</span>
                    <h3>Manage Authors</h3>
                    <p>View, add, and edit author profiles and their information.</p>
                </a>

                <a href="${pageContext.request.contextPath}/books" class="hero-card">
                    <span class="icon">📖</span>
                    <h3>Manage Books</h3>
                    <p>Browse, create, and update book entries with full details.</p>
                </a>

                <a href="${pageContext.request.contextPath}/authors/with-books" class="hero-card">
                    <span class="icon">🔗</span>
                    <h3>Join Results</h3>
                    <p>View inner join query results between Authors and Books.</p>
                </a>
            </div>
        </div>
    </div>
</body>
</html>
