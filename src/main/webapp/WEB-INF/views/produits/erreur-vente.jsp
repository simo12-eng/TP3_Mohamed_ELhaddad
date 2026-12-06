<%--
  Created by IntelliJ IDEA.
  User: mohamed_elhaddad
  Date: 11/28/26
  Time: 7:11 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Erreur de vente</title>
  </head>
  <body>
    <h2>Impossible effectuer le vente</h2>
    <p>${erreur}</p>

    <a href="${pageContext.request.contextPath}/produits" >
        Retour aux produits
    </a>

  </body>


</html>
