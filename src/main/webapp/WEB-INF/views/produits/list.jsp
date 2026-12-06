<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head><title>Produits</title></head>
    <body>

    <jsp:include page="/WEB-INF/views/header.jsp"/>
        <h1>Catalogue de produits</h1>

       <form method="GET" action="${ctx}/produits">
           <input type="text"
                  name="q"
                  placeholder="Rechercher un produit..."
                  value="<c:out value='${q}'/>"/>
                 <select name="tri">
                        <option value="nom" ${tri == 'nom' ? 'selected' : ''}>
                            Nom (A-Z)
                        </option>

                        <option value="prix" ${tri == 'prix' ? 'selected' : ''}>
                            Prix croissant
                        </option>

                        <option value="prix_desc" ${tri == 'prix_desc' ? 'selected' : ''}>
                            Prix décroissant
                        </option>

                        <option value="stock" ${tri == 'stock' ? 'selected' : ''}>
                            Stock
                        </option>
                    </select>
           <button type="submit">Rechercher</button>
       </form>
        <c:if test="${not empty sessionScope.flash}">
            <p style="color : green">
            <c:out value="${sessionScope.flash}"/>
            </p>
             <c:remove var="flash" scope="session"/>
        </c:if>
        <a href="${ctx}/produits?action=new">Ajouter un produit</a>
           <c:choose>
              <c:when test="${empty produits}"  >
                        <p>Aucun produit disponible.</p>
             </c:when>
            <c:otherwise>

                 <table border="1">
                    <tr>
                        <th>Nom</th>
                        <th>Description</th>
                        <th>Prix</th>
                        <th>Stock</th>
                        <th>Actions</th>
                    </tr>

                    <c:forEach var="p" items="${produits}">
                        <tr>
                            <td><c:out value="${p.nom}"/></td>
                            <td><c:out value="${p.description}"/></td>
                            <td><fmt:formatNumber value="${p.prix}" maxFractionDigits="2" /></td>

                         <c:choose>

                               <c:when test="${p.stock == 0}">
                                   <td style="color:red">
                                       <c:out value="${p.stock}"/>
                                   </td>
                               </c:when>

                               <c:otherwise>
                                   <td>
                                       <c:out value="${p.stock}"/>
                                   </td>
                               </c:otherwise>

                       </c:choose>

                            <td>
                                <a href="${ctx}/produits?action=edit&id=${p.id}">Editer</a>

                            <form method="POST" action="${ctx}/produits?action=delete"
                             onsubmit="return confirm('Voulez-vous vraiment supprimer ce produit ?');">
                                    <input type="hidden" name="id" value="<c:out value='${p.id}'/>">
                                    <button type="submit">Supprimer</button>
                                </form>

                                <form action="${ctx}/ventes" method="POST">
                                      <input type="hidden" name="produitId" value="${p.id}">

                                        <input type="number" name="quantite"
                                               min="1"  placeholder="Quantité">

                                        <button type="submit">Vendre</button>
                                </form>
                                <form action="${pageContext.request.contextPath}/panier" method="post">
                                    <input type="hidden" name="action" value="ajouter">

                                    <input type="hidden" name="produitId" value="${p.id}">

                                    <input type="number" name="quantite" value="1" min="1" required>

                                    <button type="submit">Au panier</button>
                                </form>
                             </td>
                        </tr>
                    </c:forEach>


                 </table>
            </c:otherwise>
           </c:choose>


        <a href="${ctx}/dashboard">Retour au tableau de bord</a>
        <a href="${ctx}/panier">
            Voir mon panier
        </a>
    </body>
</html>