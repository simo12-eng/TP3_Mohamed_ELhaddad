
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>

<html>
  <head>
    <title>Title</title>
  </head>

  <jsp:include page="/WEB-INF/views/header.jsp"/>
  <body>
          <form method="POST" action="${ctx}/produits">
          <c:choose>
                <c:when test="${not empty produit.id}">
                    <h1>Modifier le produit</h1>

                    <p>
                        ID :
                         <input type="text" name="id"
                         value="<c:out value='${produit.id}'/>" readonly>
                    </p>

                    <input type="hidden" name="id"
                           value="<c:out value='${produit.id}'/>">
                </c:when>
                <c:otherwise>
                   <h1><c:out value="Nouveau produit" /></h1>

                </c:otherwise>

          </c:choose>


             Nom : <input type="text" name ="nom" value = "<c:out value='${produit.nom}'/>">

                <c:if test="${not empty erreurs.nom}">
                 <p style="color : red"><c:out value="${erreurs.nom}"/></p>
                </c:if>


                 Description : <input type="text" name ="description" value = "<c:out value='${produit.description}'/>">
            <c:if test="${not empty erreurs.description}">
                           <p style="color : red"><c:out value="${erreurs.description}"/></p>
                          </c:if>

                   Stock : <input type="number" name ="stock" value = "<c:out value='${produit.stock}'/>">
                <c:if test="${not empty erreurs.stock}">
                               <p style="color : red"><c:out value="${erreurs.stock}"/></p>
                              </c:if>


                     Prix : <input type="number" name ="prix" value = "<c:out value='${produit.prix}'/>">
            <c:if test="${not empty erreurs.prix}">
                           <p style="color : red"><c:out value="${erreurs.prix}"/></p>
                          </c:if>

                <button type="submit"> Enregistrer   </button>
          </form>


  </body>
</html>
