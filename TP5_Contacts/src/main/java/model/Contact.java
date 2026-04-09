package model;

import java.io.Serializable;

/**
 * Classe Contact - représente un contact dans notre application.
 * 
 * Cette classe est un simple "bean" Java qui contient toutes les
 * informations d'un contact : son identifiant, son prénom, son nom,
 * son email, son téléphone et son adresse.
 * 
 * Elle implémente Serializable pour pouvoir être stockée ou transmise
 * facilement si besoin.
 * 
 * @author Khaoula Amellal
 */
public class Contact implements Serializable {

    // Identifiant de sérialisation requis par l'interface Serializable
    private static final long serialVersionUID = 1L;

    // Identifiant unique du contact dans la base de données
    private int id;

    // Prénom du contact
    private String firstName;

    // Nom de famille du contact
    private String lastName;

    // Adresse email du contact
    private String email;

    // Numéro de téléphone du contact
    private String phone;

    // Adresse postale du contact
    private String address;

    // -------------------------
    // Constructeurs
    // -------------------------

    /**
     * Constructeur vide - nécessaire pour créer un Contact sans paramètres
     * (utilisé notamment lors de la récupération depuis la base de données).
     */
    public Contact() {
    }

    /**
     * Constructeur avec tous les champs sauf l'id.
     * L'id est généré automatiquement par la base de données (auto-incrément).
     *
     * @param firstName Prénom du contact
     * @param lastName  Nom du contact
     * @param email     Email du contact
     * @param phone     Téléphone du contact
     * @param address   Adresse du contact
     */
    public Contact(String firstName, String lastName, String email, String phone, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    // -------------------------
    // Getters et Setters
    // -------------------------

    /**
     * Retourne l'identifiant du contact.
     */
    public int getId() {
        return id;
    }

    /**
     * Définit l'identifiant du contact (généralement récupéré depuis la BDD).
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retourne le prénom du contact.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Définit le prénom du contact.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Retourne le nom de famille du contact.
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Définit le nom de famille du contact.
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Retourne l'adresse email du contact.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Définit l'adresse email du contact.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retourne le numéro de téléphone du contact.
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Définit le numéro de téléphone du contact.
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Retourne l'adresse postale du contact.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Définit l'adresse postale du contact.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Méthode toString() pour afficher les informations du contact
     * sous forme de chaîne de caractères (utile pour le débogage).
     */
    @Override
    public String toString() {
        return "Contact [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName +
               ", email=" + email + ", phone=" + phone + ", address=" + address + "]";
    }
}
