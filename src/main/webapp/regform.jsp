<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:useBean id="techSupportBean" class="com.example.bean.TechSupportBean" scope="session" />

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Enregistrement Client</title>
</head>
<body>
    <h1>Formulaire d'Enregistrement</h1>
    <form action="register.jsp" method="post">
        <label for="nom">Nom:</label><br>
        <input type="text" id="nom" name="nom" required><br><br>

        <label for="prenom">Prénom:</label><br>
        <input type="text" id="prenom" name="prenom" required><br><br>

        <label for="telephone">Téléphone:</label><br>
        <input type="text" id="telephone" name="telephone" required><br><br>

        <input type="submit" value="Enregistrer">
    </form>
</body>
</html>
