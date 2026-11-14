<%--
  Created by IntelliJ IDEA.
  User: mohamed_elhaddad
  Date: 11/10/26
  Time: 4:48 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
  <head>
    <title>Title</title>
  </head>
  <body>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
  <form method="POST" action="${pageContext.request.contextPath}/login">
        Username : <input type="text" name ="username" value = "<c:out value='${param.username}'/>">
        <br><br>
        Password : <input type="password" name="password">
                <br><br>

        <c:if test="${not empty erreur}">
            <span class="erreur"> <c:out value="${erreur}" /></span>
        </c:if>

        <button type="submit"> Login </button>
  </form>
  </body>
</html>
