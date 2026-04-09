<%--
    Page de suppression d'un contact.
    
    L'utilisateur saisit l'identifiant (ID) du contact à supprimer.
    Le formulaire envoie une requête POST au ControllerServlet avec
    le paramètre do_this=delete et l'ID du contact.
    
    Une confirmation JavaScript est demandée avant la suppression
    pour éviter les suppressions accidentelles.
    
    Auteur : Khaoula Amellal
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Supprimer un contact</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        h1 {
            color: #333;
            text-align: center;
        }
        form {
            width: 50%;
            margin: 0 auto;
            background-color: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        table {
            width: 100%;
        }
        td {
            padding: 10px;
        }
        /* Champ numérique pour saisir l'ID du contact */
        input[type="number"] {
            width: 100%;
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        /* Bouton de suppression en rouge pour signaler le danger */
        input[type="submit"] {
            background-color: #f44336;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
        }
        input[type="submit"]:hover {
            background-color: #da190b;
        }
        /* Bouton d'annulation en vert */
        .cancel {
            background-color: #4CAF50;
            margin-left: 10px;
        }
        .cancel:hover {
            background-color: #45a049;
        }
        .nav {
            text-align: center;
            margin-top: 20px;
        }
        .nav a {
            color: #2196F3;
            text-decoration: none;
        }
        /* Bandeau d'avertissement en orange pour alerter l'utilisateur */
        .warning {
            background-color: #ff9800;
            color: white;
            padding: 10px;
            border-radius: 5px;
            margin-bottom: 20px;
            text-align: center;
        }
    </style>
</head>
<body>
    <h1>Supprimer un contact</h1>

    <%-- Message d'avertissement car la suppression est irréversible --%>
    <div class="warning">
        ⚠️ Attention : Cette action est irréversible !
    </div>

    <%-- Formulaire de suppression envoyé au ControllerServlet en POST --%>
    <form action="ControllerServlet" method="POST">
        <%-- Paramètre caché pour indiquer l'action "delete" au servlet --%>
        <input type="hidden" name="do_this" value="delete">

        <table>
            <tr>
                <td align="center" colspan="2"><font size="4">Entrez l'ID du contact à supprimer</font></td>
            </tr>
            <tr>
                <td>ID du contact :</td>
                <%-- L'ID est obligatoire et doit être un nombre --%>
                <td><input type="number" name="contact_id" required placeholder="Exemple: 1"></td>
            </tr>
            <tr>
                <td colspan="2" style="text-align: center;">
                    <%-- Confirmation JavaScript pour éviter une suppression accidentelle --%>
                    <input type="submit" value="Supprimer" onclick="return confirm('Êtes-vous sûr de vouloir supprimer ce contact ?')">
                    <%-- Annulation et retour à l'accueil --%>
                    <a href="ControllerServlet"><input type="button" value="Annuler" class="cancel"></a>
                </td>
            </tr>
        </table>
    </form>

    <%-- Lien de retour vers la page d'accueil --%>
    <div class="nav">
        <a href="ControllerServlet">← Retour à l'accueil</a>
    </div>
</body>
</html>
