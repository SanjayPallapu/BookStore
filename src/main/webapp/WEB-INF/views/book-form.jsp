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
                <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
                <li><a href="${pageContext.request.contextPath}/books" class="active">Books</a></li>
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
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">← Back to List</a>
        </div>

        <div class="form-container">
            <div class="card">
                <form:form action="${pageContext.request.contextPath}/books/save" method="post" modelAttribute="book">
                    <form:hidden path="id" />

                    <div class="form-group">
                        <label for="title">Book Title *</label>
                        <form:input path="title" id="title" cssClass="form-control" placeholder="Enter book title" />
                        <form:errors path="title" cssStyle="color: #f87171; font-size: 0.85rem; margin-top: 0.25rem; display: block;" />
                    </div>

                    <div class="form-group">
                        <label for="isbn">ISBN *</label>
                        <form:input path="isbn" id="isbn" cssClass="form-control" placeholder="e.g. 978-0451524935" />
                        <form:errors path="isbn" cssStyle="color: #f87171; font-size: 0.85rem; margin-top: 0.25rem; display: block;" />
                    </div>

                    <div class="form-group">
                        <label for="price">Price ($) *</label>
                        <form:input path="price" id="price" cssClass="form-control" placeholder="e.g. 9.99" type="number" step="0.01" />
                        <form:errors path="price" cssStyle="color: #f87171; font-size: 0.85rem; margin-top: 0.25rem; display: block;" />
                    </div>

                    <div class="form-group">
                        <label for="publishedYear">Published Year</label>
                        <form:input path="publishedYear" id="publishedYear" cssClass="form-control" placeholder="e.g. 2023" type="number" />
                    </div>

                    <div class="form-group">
                        <label for="author.id">Author *</label>
                        <form:select path="author.id" id="author.id" cssClass="form-control">
                            <form:option value="" label="-- Select an Author --" />
                            <c:forEach var="authorItem" items="${authors}">
                                <form:option value="${authorItem.id}" label="${authorItem.name}" />
                            </c:forEach>
                        </form:select>
                        <form:errors path="author" cssStyle="color: #f87171; font-size: 0.85rem; margin-top: 0.25rem; display: block;" />
                    </div>

                    <div style="display: flex; gap: 1rem; margin-top: 2rem;">
                        <button type="submit" class="btn btn-success">
                            <c:choose>
                                <c:when test="${book.id != null}">Update Book</c:when>
                                <c:otherwise>Save Book</c:otherwise>
                            </c:choose>
                        </button>
                        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
                    </div>
                </form:form>
            </div>
        </div>
    </div>
</body>
</html>
