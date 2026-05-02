<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css"/>
</head>
<body>
<jsp:include page="/WEB-INF/views/layout/header.jsp"/>
<main>
    <div class="card">
        <h2 style="color:#e74c3c;">${errorTitle}</h2>
        <p>${errorMessage}</p>
        <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Back to Books</a>
    </div>
</main>
</body>
</html>
