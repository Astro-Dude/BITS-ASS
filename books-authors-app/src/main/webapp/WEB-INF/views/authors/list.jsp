<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Authors</title>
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
        <h2>All Authors</h2>
        <div class="toolbar">
            <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-primary">+ Add New Author</a>
        </div>
        <table>
            <thead>
            <tr>
                <th>ID</th><th>Name</th><th>Nationality</th><th>Birth Year</th><th>Books</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="a" items="${authors}">
                <tr>
                    <td>${a.id}</td>
                    <td><c:out value="${a.name}"/></td>
                    <td><c:out value="${a.nationality}"/></td>
                    <td>${a.birthYear}</td>
                    <td>${a.books.size()}</td>
                    <td class="actions">
                        <a href="${pageContext.request.contextPath}/authors/edit/${a.id}" class="btn btn-warning">Edit</a>
                        <form action="${pageContext.request.contextPath}/authors/delete/${a.id}" method="post" class="inline-form" onsubmit="return confirm('Delete this author? Their books will also be removed.');">
                            <button type="submit" class="btn btn-danger">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty authors}">
                <tr><td colspan="6" style="text-align:center;color:#888;">No authors found.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
