<%--
    Page de test de la connexion à la base de données MySQL.
    
    Cette page JSP utilise du code Java embarqué (scriptlets) pour
    tester directement la connexion JDBC à la base de données.
    Elle affiche un message de succès (vert) ou d'erreur (rouge)
    selon le résultat de la connexion.
    
    Elle compte également le nombre de contacts présents dans la table.
    
    Attention : cette page est uniquement destinée aux tests de débogage.
    Elle ne doit pas être accessible en production.
    
    Auteur : Khaoula Amellal
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head><title>Test Database</title></head>
<body>
<h1>Test de connexion MySQL</h1>
<%
    // Paramètres de connexion à la base de données (à adapter selon la config locale)
    String url = "jdbc:mysql://localhost:3306/tp5_contacts?useSSL=false&serverTimezone=UTC";
    String user = "root";       // Utilisateur MySQL
    String password = "";       // Mot de passe MySQL

    try {
        // Chargement du driver JDBC MySQL
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Tentative de connexion à la base de données
        Connection conn = DriverManager.getConnection(url, user, password);
        out.println("<p style='color:green'>✅ Connexion réussie !</p>");

        // On exécute une simple requête pour compter les contacts dans la table
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM Contact");
        if (rs.next()) {
            out.println("<p>Nombre de contacts : " + rs.getInt("count") + "</p>");
        }

        // Fermeture de la connexion après utilisation
        conn.close();
    } catch (Exception e) {
        // En cas d'erreur, on affiche le message d'exception en rouge
        out.println("<p style='color:red'>❌ Erreur : " + e.getMessage() + "</p>");
        e.printStackTrace(response.getWriter());
    }
%>
</body>
</html>
