package com.example.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

import com.example.bean.TechSupportBean;

@WebServlet("/submitRequest")
public class MyServlet extends HttpServlet {

    private static final String VUE_RESULTAT = "/WEB-INF/response.jsp";  // Page de confirmation

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Récupération des paramètres du formulaire depuis la requête
        String email = request.getParameter("email");
        String logiciel = request.getParameter("logiciel");
        String systeme = request.getParameter("systeme");
        String description = request.getParameter("description");

        // Validation basique des paramètres (peut être améliorée)
        if (email == null || logiciel == null || systeme == null || description == null) {
            // Si des champs sont manquants, on redirige vers le formulaire
            response.sendRedirect("techSupport.html");
            return;
        }

        // Création et initialisation du bean avec les données récupérées
        TechSupportBean techSupportBean = new TechSupportBean();
        techSupportBean.setEmail(email);
        techSupportBean.setLogiciel(logiciel);
        techSupportBean.setSysteme(systeme);
        techSupportBean.setDescription(description);

        // Vérifier si l'email existe
        if (techSupportBean.isEmailExists()) {
            // Si l'email existe déjà, on redirige vers la page de réponse
        	request.setAttribute("techSupportBean", techSupportBean); 
            RequestDispatcher dispatcher = request.getRequestDispatcher(VUE_RESULTAT);
            dispatcher.forward(request, response);
        } else {
            // Si l'email n'existe pas, enregistrer la demande dans la base de données
            techSupportBean.registerUser();
            // Après l'enregistrement, on redirige vers la page de confirmation
            response.sendRedirect("response.jsp");
        }
    }
}
