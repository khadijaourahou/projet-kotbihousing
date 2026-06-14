package com.revesion.controller;

import com.revesion.model.Contact;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/contact")
public class ContactServlet extends HttpServlet {

    // La liste est déclarée ICI, comme attribut de la classe
    // → elle reste en mémoire tant que le serveur tourne
    private List<Contact> contacts = new ArrayList<>();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // On donne la liste à la JSP via "attribut de requête"
        request.setAttribute("contacts", contacts);

        // On "transfère" l'affichage vers la JSP (sans recharger la page)
        request.getRequestDispatcher("listeContacts.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Récupérer les valeurs envoyées par le formulaire
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String tel = request.getParameter("telephone");

        // Vérification : le nom ne doit pas être vide
        if (nom == null || nom.trim().isEmpty()) {
            request.setAttribute("erreur", "Le nom ne peut pas être vide !");
            request.setAttribute("contacts", contacts);
            request.getRequestDispatcher("listeContacts.jsp").forward(request, response);
            return; // on arrête ici
        }

        // 2. Créer l'objet Contact
        Contact c = new Contact(nom, email, tel);

        // 3. L'ajouter à la liste
        contacts.add(c);

        // 4. Rediriger vers doGet (URL /contact en GET)
        response.sendRedirect("contact");
    }
}