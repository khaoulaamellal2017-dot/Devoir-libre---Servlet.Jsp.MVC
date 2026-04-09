package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe ContactFacade - couche d'accès aux données (DAO) pour les contacts.
 *
 * Cette classe gère toutes les interactions avec la base de données MySQL.
 * Elle propose les opérations CRUD (Create, Read, Update, Delete) ainsi qu'une
 * recherche par mot-clé.
 *
 * On utilise JDBC pour se connecter à MySQL et exécuter les requêtes SQL.
 * Les PreparedStatement sont utilisés pour éviter les injections SQL.
 *
 * @author Khaoula Amellal
 */
public class ContactFacade {

    // -------------------------
    // Paramètres de connexion à la base de données MySQL
    // Pensez à modifier ces valeurs selon votre configuration locale
    // -------------------------
    private static final String URL = "jdbc:mysql://localhost:3306/tp5_contacts?useSSL=false&serverTimezone=UTC";
    private static final String USERNAME = "root";  // Nom d'utilisateur MySQL
    private static final String PASSWORD = "";      // Mot de passe MySQL (vide par défaut)

    /**
     * Bloc statique pour charger le driver JDBC de MySQL une seule fois
     * au moment du chargement de la classe.
     * Si le driver n'est pas trouvé, une erreur est affichée dans la console.
     */
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Méthode utilitaire pour obtenir une connexion à la base de données.
     * Elle est appelée dans chaque méthode qui a besoin d'accéder à la BDD.
     *
     * @return un objet Connection vers la base de données
     * @throws SQLException si la connexion échoue
     */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    /**
     * Récupère tous les contacts de la base de données, triés par ID.
     * 
     * On parcourt le ResultSet ligne par ligne pour construire
     * la liste de contacts à retourner.
     *
     * @return la liste de tous les contacts, ou une liste vide si aucun contact
     */
    public List<Contact> findAll() {
        List<Contact> contacts = new ArrayList<>();
        // Requête SQL pour sélectionner tous les contacts triés par ID
        String sql = "SELECT * FROM contact ORDER BY ID_CONTACT";

        // try-with-resources pour fermer automatiquement la connexion après utilisation
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // On parcourt chaque ligne du résultat
            while (rs.next()) {
                // On crée un objet Contact pour chaque ligne
                Contact contact = new Contact();
                contact.setId(rs.getInt("ID_CONTACT"));
                contact.setFirstName(rs.getString("FIRSTNAME"));
                contact.setLastName(rs.getString("LASTNAME"));
                contact.setEmail(rs.getString("EMAIL"));
                contact.setPhone(rs.getString("PHONE"));
                contact.setAddress(rs.getString("ADDRESS"));
                contacts.add(contact);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contacts;
    }

    /**
     * Insère un nouveau contact dans la base de données.
     * 
     * On utilise un PreparedStatement avec des paramètres (?) pour
     * sécuriser la requête et éviter les injections SQL.
     *
     * @param contact l'objet Contact à enregistrer (sans id, car auto-généré)
     * @return true si l'insertion a réussi, false sinon
     */
    public boolean createContact(Contact contact) {
        // Requête d'insertion avec des paramètres positionnels
        String sql = "INSERT INTO contact (FIRSTNAME, LASTNAME, EMAIL, PHONE, ADDRESS) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // On remplace les ? par les vraies valeurs du contact
            pstmt.setString(1, contact.getFirstName());
            pstmt.setString(2, contact.getLastName());
            pstmt.setString(3, contact.getEmail());
            pstmt.setString(4, contact.getPhone());
            pstmt.setString(5, contact.getAddress());

            // executeUpdate retourne le nombre de lignes affectées
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Supprime un contact de la base de données en fonction de son identifiant.
     *
     * @param id l'identifiant du contact à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    public boolean deleteContact(int id) {
        // Requête de suppression ciblant un contact par son ID
        String sql = "DELETE FROM contact WHERE ID_CONTACT = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Met à jour les informations d'un contact existant dans la base de données.
     * On identifie le contact à modifier grâce à son ID.
     *
     * @param contact l'objet Contact avec les nouvelles valeurs (doit avoir un ID valide)
     * @return true si la mise à jour a réussi, false sinon
     */
    public boolean updateContact(Contact contact) {
        // Requête de mise à jour de tous les champs d'un contact
        String sql = "UPDATE contact SET FIRSTNAME=?, LASTNAME=?, EMAIL=?, PHONE=?, ADDRESS=? WHERE ID_CONTACT=?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // On renseigne les nouveaux champs
            pstmt.setString(1, contact.getFirstName());
            pstmt.setString(2, contact.getLastName());
            pstmt.setString(3, contact.getEmail());
            pstmt.setString(4, contact.getPhone());
            pstmt.setString(5, contact.getAddress());
            // L'ID est mis en dernier pour la clause WHERE
            pstmt.setInt(6, contact.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Recherche un contact par son identifiant unique.
     * Utilisée notamment pour afficher le formulaire de modification pré-rempli.
     *
     * @param id l'identifiant du contact recherché
     * @return le Contact trouvé, ou null si aucun contact ne correspond à cet ID
     */
    public Contact findById(int id) {
        String sql = "SELECT * FROM contact WHERE ID_CONTACT = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            // Si une ligne est trouvée, on crée et retourne l'objet Contact correspondant
            if (rs.next()) {
                Contact contact = new Contact();
                contact.setId(rs.getInt("ID_CONTACT"));
                contact.setFirstName(rs.getString("FIRSTNAME"));
                contact.setLastName(rs.getString("LASTNAME"));
                contact.setEmail(rs.getString("EMAIL"));
                contact.setPhone(rs.getString("PHONE"));
                contact.setAddress(rs.getString("ADDRESS"));
                return contact;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // Retourne null si aucun contact trouvé avec cet ID
        return null;
    }

    /**
     * Recherche des contacts dont le prénom, le nom ou l'email contient le mot-clé donné.
     * 
     * On utilise l'opérateur LIKE avec des % pour faire une recherche partielle
     * (par exemple, "jean" trouvera "Jean", "Jean-Pierre", etc.).
     *
     * @param keyword le mot-clé à rechercher dans les champs prénom, nom et email
     * @return la liste des contacts correspondants, ou une liste vide si aucun résultat
     */
    public List<Contact> searchContacts(String keyword) {
        List<Contact> contacts = new ArrayList<>();
        // La recherche porte sur le prénom, le nom et l'email
        String sql = "SELECT * FROM contact WHERE FIRSTNAME LIKE ? OR LASTNAME LIKE ? OR EMAIL LIKE ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // On entoure le mot-clé avec des % pour une recherche "contient"
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);

            ResultSet rs = pstmt.executeQuery();

            // On parcourt les résultats et on construit la liste
            while (rs.next()) {
                Contact contact = new Contact();
                contact.setId(rs.getInt("ID_CONTACT"));
                contact.setFirstName(rs.getString("FIRSTNAME"));
                contact.setLastName(rs.getString("LASTNAME"));
                contact.setEmail(rs.getString("EMAIL"));
                contact.setPhone(rs.getString("PHONE"));
                contact.setAddress(rs.getString("ADDRESS"));
                contacts.add(contact);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contacts;
    }
}
