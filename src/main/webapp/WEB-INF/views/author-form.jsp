<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - Bookstore Management</title>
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
                <li><a href="${pageContext.request.contextPath}/authors" class="active">Authors</a></li>
                <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
                <li><a href="${pageContext.request.contextPath}/authors/with-books">Join Results</a></li>
            </ul>
        </div>
    </nav>

    <div class="container">
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">❌ ${errorMessage}</div>
        </c:if>

        <div class="page-header">
            <h1>${pageTitle}</h1>
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">← Back to List</a>
        </div>

        <div class="form-container">
            <div class="card">
                <form:form action="${pageContext.request.contextPath}/authors/save" method="post" modelAttribute="author">
                    <form:hidden path="id" />

                    <div class="form-group">
                        <label for="name">Full Name *</label>
                        <form:input path="name" id="name" cssClass="form-control" placeholder="Enter author's full name" />
                        <form:errors path="name" cssStyle="color: #f87171; font-size: 0.85rem; margin-top: 0.25rem; display: block;" />
                    </div>

                    <div class="form-group">
                        <label for="email">Email Address *</label>
                        <form:input path="email" id="email" cssClass="form-control" placeholder="Enter email address" type="email" />
                        <form:errors path="email" cssStyle="color: #f87171; font-size: 0.85rem; margin-top: 0.25rem; display: block;" />
                    </div>

                    <div class="form-group">
                        <label for="nationality">Nationality</label>
                        <form:input path="nationality" id="nationality" cssClass="form-control" placeholder="Enter nationality" />
                    </div>

                    <div style="display: flex; gap: 1rem; margin-top: 2rem;">
                        <button type="submit" class="btn btn-success">
                            <c:choose>
                                <c:when test="${author.id != null}">Update Author</c:when>
                                <c:otherwise>Save Author</c:otherwise>
                            </c:choose>
                        </button>
                        <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
                    </div>
                </form:form>
            </div>
        </div>
    </div>
</body>
</html>
