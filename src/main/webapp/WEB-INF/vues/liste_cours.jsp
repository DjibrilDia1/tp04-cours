<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.supdeco.tp04.modele.Cours" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des cours</title>
</head>
<body>
<h1>Liste des cours</h1>

<p><a href="cours?action=nouveau">+ Nouveau cours</a></p>

<%
    List<Cours> listeCours = (List<Cours>) request.getAttribute("listeCours");
%>

<% if (listeCours == null || listeCours.isEmpty()) { %>
    <p>Aucun cours trouvé.</p>
<% } else { %>
    <table border="1" cellpadding="6">
        <tr>
            <th>Code</th>
            <th>Intitulé</th>
            <th>Crédits</th>
            <th>Enseignant</th>
            <th>Actions</th>
        </tr>
        <% for (Cours c : listeCours) { %>
        <tr>
            <td><%= c.getCode() %></td>
            <td><%= c.getIntitule() %></td>
            <td><%= c.getCredits() %></td>
            <td><%= c.getEnseignant() %></td>
            <td>
                <a href="cours?action=modifier&id=<%= c.getId() %>">Modifier</a>
                &nbsp;|&nbsp;
                <a href="cours?action=supprimer&id=<%= c.getId() %>"
                   onclick="return confirm('Supprimer ce cours ?')">Supprimer</a>
            </td>
        </tr>
        <% } %>
    </table>
<% } %>

</body>
</html>