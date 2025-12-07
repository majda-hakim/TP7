package com.catalogue.web;

import com.catalogue.entities.Produit;
import com.catalogue.services.ICatalogueLocal;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public class CatalogueServlet extends HttpServlet {

    @EJB
    private ICatalogueLocal metier;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action == null) action = "liste";

        switch (action) {

            case "add":
                // --- insertion d'un produit ---
                metier.addProduit("PC Dell", 5500, 10);
                req.getRequestDispatcher("success.xhtml").forward(req, resp);
                break;

            case "liste":
                // --- afficher la liste ---
                List<Produit> produits = metier.getProduits();
                req.setAttribute("produits", produits);
                req.getRequestDispatcher("listeProduits.jsp").forward(req, resp);
                break;

            default:
                resp.getWriter().println("Action inconnue !");
        }
    }
}
