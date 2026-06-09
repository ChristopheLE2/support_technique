package com.example.bean;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class TechSupportBean {
    private String email;
    private String description;
    private String nom;
    private String prenom;
    private String telephone;
    private String logiciel;
    private String systeme;

    private String dbURL;
    private String dbUser;
    private String dbPass;
    
    public TechSupportBean() {
        Properties props = new Properties();

        try (InputStream is =
                getClass().getClassLoader().getResourceAsStream("config.properties")) {

        	if (is == null) {
                throw new RuntimeException("config.properties introuvable");
            }

            props.load(is);
        

            this.dbURL = props.getProperty("dbURL");
            this.dbUser = props.getProperty("dbUser");
            this.dbPass = props.getProperty("dbPass");

        } catch (IOException e) {
            throw new RuntimeException(
                "Impossible de charger config.properties", e);
        }
    }

    // Getters et Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    
    public String getLogiciel() { return logiciel; }
    public void setLogiciel(String logiciel) { this.logiciel = logiciel; }
    
    public String getSysteme() { return systeme; }
    public void setSysteme(String systeme) { this.systeme = systeme; }


    // Méthode pour vérifier si l'email existe
    public boolean isEmailExists() {
        boolean exists = false;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(dbURL, dbUser , dbPass);
            String sql = "SELECT * FROM support_requests WHERE email = ?";
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            exists = resultSet.next();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }
    
    //Méthode pour ajouter une demande par un utilisateur qui existe déjà
    public Map<String, String> getUserDetailsByEmail(String email) {
        Map<String, String> userDetails = new HashMap<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(dbURL, dbUser, dbPass)) {
                String sql = "SELECT nom, prenom, telephone FROM support_requests WHERE email = ?";
                try (PreparedStatement statement = conn.prepareStatement(sql)) {
                    statement.setString(1, email);
                    try (ResultSet resultSet = statement.executeQuery()) {
                        if (resultSet.next()) {
                            userDetails.put("nom", resultSet.getString("nom"));
                            userDetails.put("prenom", resultSet.getString("prenom"));
                            userDetails.put("telephone", resultSet.getString("telephone"));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return userDetails;
    }


    // Méthode pour enregistrer un nouvel utilisateur
    public void registerUser () {        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(dbURL, dbUser , dbPass);
            String sql = "INSERT INTO support_requests (nom, prenom, telephone, email, logiciel, systeme, description) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1, nom);
            statement.setString(2, prenom);
            statement.setString(3, telephone);
            statement.setString(4, email);
            statement.setString(5, logiciel);
            statement.setString(6, systeme);
            statement.setString(7, description);
            statement.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}