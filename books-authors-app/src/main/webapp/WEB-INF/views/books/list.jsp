<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css"/>
</head>
<body>
<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<main>
    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <div class="card">
        <h2>All Books</h2>
        <p class="subtitle">List of every book with its author (rendered from a Spring Data <code>findAll</code>).</p>
        <div class="toolbar">
            <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">+ Add New Book</a>
        </div>
        <table>
            <thead>
            <tr>
                <th>ID</th><th>Title</th><th>ISBN</th><th>Year</th><th>Genre</th><th>Author</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="b" items="${books}">
                <tr>
                    <td>${b.id}</td>
                    <td><c:out value="${b.title}"/></td>
                    <td><c:out value="${b.isbn}"/></td>
                    <td>${b.publishedYear}</td>
                    <td><c:out value="${b.genre}"/></td>
                    <td><c:out value="${b.author.name}"/></td>
                    <td class="actions">
                        <a href="${pageContext.request.contextPath}/books/edit/${b.id}" class="btn btn-warning">Edit</a>
                        <form action="${pageContext.request.contextPath}/books/delete/${b.id}" method="post" class="inline-form" onsubmit="return confirm('Delete this book?');">
                            <button type="submit" class="btn btn-danger">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty books}">
                <tr><td colspan="7" style="text-align:center;color:#888;">No books found.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>

    <div class="card">
        <h2>Books &times; Authors (Inner Join)</h2>
        <p class="subtitle">Result of the custom JPQL inner-join query in <code>BookRepository.findBookAuthorJoin()</code>.</p>
        <table>
            <thead>
            <tr>
                <th>Author</th><th>Nationality</th><th>Book Title</th><th>ISBN</th><th>Year</th><th>Genre</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="row" items="${joinRows}">
                <tr>
                    <td><c:out value="${row[4]}"/></td>
                    <td><c:out value="${row[5]}"/></td>
                    <td><c:out value="${row[0]}"/></td>
                    <td><c:out value="${row[1]}"/></td>
                    <td>${row[2]}</td>
                    <td><c:out value="${row[3]}"/></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
