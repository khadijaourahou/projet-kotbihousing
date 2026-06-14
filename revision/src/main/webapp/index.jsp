<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<body>
    <h2>Ajouter un contact</h2>

    <%-- Affiche le message d'erreur s'il existe --%>
    <% if (request.getAttribute("erreur") != null) { %>
        <p style="color:red"><%= request.getAttribute("erreur") %></p>
    <% } %>

    <form action="contact" method="post">
        Nom : <input type="text" name="nom"/><br/>
        Email : <input type="text" name="email"/><br/>
        Téléphone : <input type="text" name="telephone"/><br/>
        <input type="submit" value="Ajouter"/>
    </form>

    <a href="contact">Voir la liste des contacts</a>
</body>
</html>