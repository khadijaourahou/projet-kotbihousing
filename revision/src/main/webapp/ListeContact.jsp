<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<body>
    <h2>Liste des contacts</h2>
    <table border="1">
        <tr><th>Nom</th><th>Email</th><th>Téléphone</th><th>Action</th></tr>

        <c:forEach items="${contacts}" var="c" varStatus="status">
            <tr>
                <td>${c.nom}</td>
                <td>${c.email}</td>
                <td>${c.telephone}</td>
                <td><a href="contact?action=delete&index=${status.index}">Supprimer</a></td>
            </tr>
        </c:forEach>
    </table>

    <a href="index.jsp">Ajouter un contact</a>
</body>
</html>