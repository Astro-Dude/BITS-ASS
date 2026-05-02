<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title><c:choose><c:when test="${author.id == null}">Add Author</c:when><c:otherwise>Edit Author</c:otherwise></c:choose></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css"/>
</head>
<body>
<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<main>
    <div class="card" style="max-width:640px;">
        <h2><c:choose><c:when test="${author.id == null}">Add a New Author</c:when><c:otherwise>Edit Author</c:otherwise></c:choose></h2>

        <c:set var="action" value="${pageContext.request.contextPath}/authors"/>
        <c:if test="${author.id != null}">
            <c:set var="action" value="${pageContext.request.contextPath}/authors/update/${author.id}"/>
        </c:if>

        <form:form action="${action}" method="post" modelAttribute="author">
            <div class="form-group">
                <label for="name">Name</label>
                <form:input path="name" id="name" required="true"/>
                <form:errors path="name" cssClass="error-text" element="div"/>
            </div>
            <div class="form-group">
                <label for="nationality">Nationality</label>
                <form:input path="nationality" id="nationality"/>
            </div>
            <div class="form-group">
                <label for="birthYear">Birth Year</label>
                <form:input path="birthYear" id="birthYear" type="number"/>
            </div>
            <button type="submit" class="btn btn-success">
                <c:choose><c:when test="${author.id == null}">Create Author</c:when><c:otherwise>Update Author</c:otherwise></c:choose>
            </button>
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
        </form:form>
    </div>
</main>
</body>
</html>
