package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Contact;
import model.ContactFacade;

/**
 * Servlet principal - ControllerServlet.
 *
 * Ce servlet joue le rôle de "contrôleur" dans l'architecture MVC
 * (Modèle - Vue - Contrôleur). Il intercepte toutes les requêtes HTTP
 * envoyées par l'utilisateur et décide quelle action effectuer selon
 * le paramètre "do_this" reçu.
 *
 * Les actions possibles sont :
 *   - (aucune action) → afficher la liste de tous les contacts
 *   - "create"        → ajouter un nouveau contact
 *   - "delete"        → supprimer un contact existant
 *   - "update"        → modifier un contact existant
 *   - "search"        → rechercher des contacts par mot-clé
 *
 * @author Khaoula Amellal
 */
public class ControllerServlet extends HttpServlet {

    // Instance de la facade qui gère l'accès à la base de données
    private ContactFacade contactFacade;

    /**
     * Constructeur par défaut, requis par la spécification Servlet.
     */
    public ControllerServlet() {
        super();
    }

    /**
     * Méthode d'initialisation appelée une seule fois au démarrage du servlet.
     * On instancie ici la façade pour éviter de la recréer à chaque requête.
     *
     * @param config la configuration du servlet
     * @throws ServletException en cas d'erreur d'initialisation
     */
    public void init(ServletConfig config) throws ServletException {
        System.out.println("*** Initialisation du ControllerServlet.");
        super.init(config);
        // Création de la façade qui sera utilisée tout au long de la session
        contactFacade = new ContactFacade();
    }

    /**
     * Traitement des requêtes GET.
     * On redirige simplement vers doPost pour centraliser le traitement.
     *
     * @param request  la requête HTTP reçue
     * @param response la réponse HTTP à envoyer
     */
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    /**
     * Méthode principale de traitement des requêtes (GET et POST).
     * 
     * On lit le paramètre "do_this" pour savoir quelle opération réaliser,
     * puis on appelle la méthode correspondante dans la façade.
     *
     * @param request  la requête HTTP reçue
     * @param response la réponse HTTP à envoyer
     */
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {

        // On récupère le paramètre qui indique l'action à effectuer
        String do_this = request.getParameter("do_this");

        if (do_this == null) {
            // Aucune action spécifiée → on affiche la page d'accueil avec la liste des contacts

            ServletContext sc = getServletContext();
            RequestDispatcher rd = sc.getRequestDispatcher("/accueil.jsp");

            // On charge tous les contacts depuis la BDD et on les transmet à la JSP
            request.setAttribute("listContacts", contactFacade.findAll());
            rd.forward(request, response);

        } else if (do_this.equals("delete")) {
            // -----------------------------------------------
            // Action : supprimer un contact
            // -----------------------------------------------

            // On récupère l'ID du contact à supprimer depuis le formulaire
            String idStr = request.getParameter("contact_id");

            if (idStr == null || idStr.isEmpty()) {
                // Aucun ID fourni → on redirige vers le formulaire de suppression
                response.sendRedirect("removeContact.jsp");
            } else {
                // ID valide → on convertit en entier et on supprime le contact
                int id = Integer.parseInt(idStr);
                contactFacade.deleteContact(id);
                // Retour à la page d'accueil après suppression
                response.sendRedirect("ControllerServlet");
            }

        } else if (do_this.equals("create")) {
            // -----------------------------------------------
            // Action : créer un nouveau contact
            // -----------------------------------------------

            // On vérifie que le nom est bien renseigné (champ obligatoire)
            String lastName = request.getParameter("lastName");

            if (lastName == null || lastName.isEmpty()) {
                // Nom manquant → on redirige vers le formulaire d'ajout
                response.sendRedirect("addContact.jsp");
            } else {
                // On construit l'objet Contact à partir des données du formulaire
                Contact contact = new Contact();
                contact.setFirstName(request.getParameter("firstName"));
                contact.setLastName(lastName);
                contact.setEmail(request.getParameter("email"));
                contact.setPhone(request.getParameter("phone"));
                contact.setAddress(request.getParameter("address"));

                // Enregistrement du contact en base de données
                contactFacade.createContact(contact);
                // Retour à la page d'accueil après création
                response.sendRedirect("ControllerServlet");
            }

        } else if (do_this.equals("update")) {
            // -----------------------------------------------
            // Action : modifier un contact existant
            // -----------------------------------------------

            // Première étape : l'utilisateur soumet l'ID du contact à modifier
            // Deuxième étape : l'utilisateur soumet le formulaire avec les nouvelles données
            String idStr = request.getParameter("id");

            if (idStr == null || idStr.isEmpty()) {
                // Pas encore d'ID de contact définitif → on vérifie si on cherche un contact
                String contactId = request.getParameter("contact_id");

                if (contactId != null && !contactId.isEmpty()) {
                    // Un contact_id est fourni → on charge le contact depuis la BDD
                    int id = Integer.parseInt(contactId);
                    Contact contact = contactFacade.findById(id);
                    // On transmet le contact à la JSP pour pré-remplir le formulaire
                    request.setAttribute("contact", contact);
                    RequestDispatcher rd = getServletContext().getRequestDispatcher("/updateContact.jsp");
                    rd.forward(request, response);
                } else {
                    // Aucun ID fourni → on affiche le formulaire vide pour saisir l'ID
                    response.sendRedirect("updateContact.jsp");
                }
            } else {
                // L'ID définitif est présent → on met à jour le contact avec les nouvelles infos
                int id = Integer.parseInt(idStr);
                Contact contact = new Contact();
                contact.setId(id);
                contact.setFirstName(request.getParameter("firstName"));
                contact.setLastName(request.getParameter("lastName"));
                contact.setEmail(request.getParameter("email"));
                contact.setPhone(request.getParameter("phone"));
                contact.setAddress(request.getParameter("address"));

                // Mise à jour en base de données
                contactFacade.updateContact(contact);
                // Retour à la page d'accueil après modification
                response.sendRedirect("ControllerServlet");
            }

        } else if (do_this.equals("search")) {
            // -----------------------------------------------
            // Action : rechercher des contacts par mot-clé
            // -----------------------------------------------

            String keyword = request.getParameter("keyword");

            if (keyword == null || keyword.isEmpty()) {
                // Aucun mot-clé saisi → on affiche simplement le formulaire de recherche
                response.sendRedirect("searchContact.jsp");
            } else {
                // On lance la recherche dans la base de données
                List<Contact> results = contactFacade.searchContacts(keyword);
                // On transmet les résultats et le mot-clé à la JSP pour les afficher
                request.setAttribute("searchResults", results);
                request.setAttribute("searchKeyword", keyword);
                RequestDispatcher rd = getServletContext().getRequestDispatcher("/searchContact.jsp");
                rd.forward(request, response);
            }
        }
    }
}
