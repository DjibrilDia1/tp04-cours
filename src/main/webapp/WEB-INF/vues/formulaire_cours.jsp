<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${cours != null ? 'Modifier' : 'Nouveau'} cours</title>
</head>
<body>

<h1>${cours != null ? 'Modifier le cours' : 'Nouveau cours'}</h1>

<form method="post" action="cours">
    <input type="hidden" name="id" value="${cours.id}">

    <label>Code * <br>
        <input type="text" name="code" value="${cours.code}" required>
    </label><br><br>

    <label>Intitulé * <br>
        <input type="text" name="intitule" value="${cours.intitule}" required>
    </label><br><br>

    <label>Crédits * <br>
        <input type="number" name="credits" value="${cours.credits}" min="1" required>
    </label><br><br>

    <label>Enseignant * <br>
        <input type="text" name="enseignant" value="${cours.enseignant}" required>
    </label><br><br>

    <button type="submit">Enregistrer</button>
</form>

<p><a href="cours?action=liste">&larr; Retour à la liste</a></p>

</body>
</html>