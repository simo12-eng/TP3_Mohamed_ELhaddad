
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mon panier</title>
</head>
<body>

<h1>Mon panier</h1>

<c:if test="${not empty sessionScope.flash}">
    <p>${sessionScope.flash}</p>
    <c:remove var="flash" scope="session"/>
</c:if>

<c:choose>
    <c:when test="${empty lignes}">
        <p>Votre panier est vide.</p>
    </c:when>

    <c:otherwise>
        <table border="1">
            <tr>
                <th>Produit</th>
                <th>Prix</th>
                <th>Quantité</th>
                <th>Sous-total</th>
                <th>Action</th>
            </tr>

            <c:forEach items="${lignes}" var="ligne">
                <tr>
                    <td>${ligne.produit.nom}</td>
                    <td>${ligne.produit.prix}</td>
                    <td>${ligne.quantite}</td>
                    <td>${ligne.sousTotal}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/panier"
                              method="post">
                            <input type="hidden" name="action" value="retirer">
                            <input type="hidden" name="produitId"
                                   value="${ligne.produit.id}">
                            <button type="submit">Retirer</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

        <h3>Total : ${total}</h3>

        <form action="${pageContext.request.contextPath}/panier"
              method="post">
            <input type="hidden" name="action" value="commander">
            <button type="submit">Commander</button>
        </form>
    </c:otherwise>
</c:choose>

<a href="${pageContext.request.contextPath}/produits">
    Retour aux produits
</a>

</body>
</html>
