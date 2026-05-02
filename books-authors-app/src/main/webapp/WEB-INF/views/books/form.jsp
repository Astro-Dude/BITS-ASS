<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title><c:choose><c:when test="${book.id == null}">Add Book</c:when><c:otherwise>Edit Book</c:otherwise></c:choose></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css"/>
</head>
<body>
<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<main>
    <div class="card" style="max-width:640px;">
        <h2><c:choose><c:when test="${book.id == null}">Add a New Book</c:when><c:otherwise>Edit Book</c:otherwise></c:choose></h2>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <c:set var="action" value="${pageContext.request.contextPath}/books"/>
        <c:if test="${book.id != null}">
            <c:set var="action" value="${pageContext.request.contextPath}/books/update/${book.id}"/>
        </c:if>

        <form:form action="${action}" method="post" modelAttribute="book">
            <div class="form-group">
                <label for="title">Title</label>
                <form:input path="title" id="title" required="true"/>
                <form:errors path="title" cssClass="error-text" element="div"/>
            </div>
            <div class="form-group">
                <label for="isbn">ISBN</label>
                <form:input path="isbn" id="isbn"/>
                <form:errors path="isbn" cssClass="error-text" element="div"/>
            </div>
            <div class="form-group">
                <label for="publishedYear">Published Year</label>
                <form:input path="publishedYear" id="publishedYear" type="number"/>
            </div>
            <div class="form-group">
                <label for="genre">Genre</label>
                <form:input path="genre" id="genre"/>
            </div>
            <div class="form-group">
                <label for="authorId">Author</label>
                <select name="authorId" id="authorId" required>
                    <option value="">-- Select an Author --</option>
                    <c:forEach var="a" items="${authors}">
                        <option value="${a.id}" <c:if test="${book.author != null && book.author.id == a.id}">selected</c:if>>
                            <c:out value="${a.name}"/>
                        </option>
                    </c:forEach>
                </select>
            </div>
            <button type="submit" class="btn btn-success">
                <c:choose><c:when test="${book.id == null}">Create Book</c:when><c:otherwise>Update Book</c:otherwise></c:choose>
            </button>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
        </form:form>
    </div>
</main>
</body>
</html>
