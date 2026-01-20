<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Guests</title>
</head>
<body>
<h1>Guests</h1>
<form method="POST" action="Visitors">
    Your name: <input type="text" name="name" />
    <input type="submit" value="Submit" />
</form>

<c:choose>
    <c:when test="${empty visitors}">
        <p>You are the first visitor</p>
    </c:when>
    <c:otherwise>
        <h2>Visitors so far:</h2>
        <ol>
            <c:forEach var="visitor" items="${visitors}">
                <li>${visitor.name}</li>
            </c:forEach>
        </ol>
    </c:otherwise>
</c:choose>
</body>
</html>