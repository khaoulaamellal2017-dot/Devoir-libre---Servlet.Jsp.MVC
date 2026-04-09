<%--
    Page de test JSTL.
    
    Cette page sert uniquement à vérifier que la bibliothèque JSTL
    est correctement configurée dans le projet.
    On utilise <c:set> pour créer une variable et <c:out> pour l'afficher.
    
    Auteur : Khaoula Amellal
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><title>Test JSTL</title></head>
<body>
    <%-- On crée une variable JSTL et on l'affiche pour confirmer que JSTL fonctionne --%>
    <c:set var="test" value="JSTL fonctionne !" />
    <c:out value="${test}" />
</body>
</html>
