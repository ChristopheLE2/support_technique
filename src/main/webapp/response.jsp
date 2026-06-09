<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:useBean id="techSupportBean" class="com.example.bean.TechSupportBean" scope="session" />

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Confirmation</title>
</head>
<body>
    <jsp:include page="banner.jsp" /><br>
    
    <h2>Résumé de votre demande</h2>
    <p><strong>Nom:</strong> <%=techSupportBean.getNom()%></p>
    <p><strong>Prénom:</strong> <%=techSupportBean.getPrenom()%></p>
    <p><strong>Téléphone:</strong> <%=techSupportBean.getTelephone()%></p>
    <p><strong>Email:</strong> <%=techSupportBean.getEmail()%> </p>
    <p><strong>Logiciel:</strong> <%=techSupportBean.getLogiciel() %></p>
    <p><strong>Système d'exploitation:</strong> <%=techSupportBean.getSysteme()%></p>
    <p><strong>Description du problème:</strong> <%=techSupportBean.getDescription()%></p>
    
    <p>Votre demande a été enregistrée avec succès. Nous vous contacterons bientôt.</p>
</body>
</html>
