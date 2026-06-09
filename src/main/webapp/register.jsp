<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:useBean id="techSupportBean" class="com.example.bean.TechSupportBean" scope="session" />

<%
    // Récupération des paramètres du formulaire
    String nom = request.getParameter("nom");
    String prenom = request.getParameter("prenom");
    String telephone = request.getParameter("telephone");

    // Mise à jour des propriétés du bean
    techSupportBean.setNom(nom);
    techSupportBean.setPrenom(prenom);
    techSupportBean.setTelephone(telephone);

    // Enregistrement de l'utilisateur
    techSupportBean.registerUser();

    // Redirection vers la page de réponse
    response.sendRedirect("response.jsp");
%>
