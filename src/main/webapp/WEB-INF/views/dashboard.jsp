<%--
  Created by IntelliJ IDEA.
  User: mohamed_elhaddad
  Date: 11/10/26
  Time: 4:48 PM
  To change this template use File | Settings | File Templates.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Title</title>
  </head>
  <body>
<jsp:include page="/WEB-INF/views/header.jsp"/>
    <h1> Bienvenue user </h1>

    <a href="${pageContext.request.contextPath}/produits">Gestion des produits</a>
    <br><br>
    <a href="${pageContext.request.contextPath}/logout">LogOut</a>

  </body>
</html>
