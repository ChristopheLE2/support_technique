<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:useBean id="techSupportBean" class="com.example.bean.TechSupportBean" scope="session" />
<%@ page import="java.util.Map"%>

<%
    // Récupération des paramètres de la requête
    String email = request.getParameter("email");
	String logiciel = request.getParameter("logiciel");
	String systeme = request.getParameter("systeme");
    String description = request.getParameter("description");

    // Mise à jour du bean
    techSupportBean.setEmail(email);
    techSupportBean.setLogiciel(logiciel);
    techSupportBean.setSysteme(systeme);
    techSupportBean.setDescription(description);

    // Vérification si l'email existe déjà
    if (techSupportBean.isEmailExists()) {
    	Map<String, String> userDetails = techSupportBean.getUserDetailsByEmail(email);
    	techSupportBean.setNom(userDetails.get("nom"));
    	techSupportBean.setPrenom(userDetails.get("prenom"));
    	techSupportBean.setTelephone(userDetails.get("telephone"));
    	// Enregistrement de la requete
        techSupportBean.registerUser();
        response.sendRedirect("response.jsp");
    } else {
        response.sendRedirect("regform.jsp");
    }
%>
