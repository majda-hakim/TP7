package com.catalogue.web;

import com.catalogue.services.ICatalogueLocal;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.util.List;

@Named("catBean")   // ⚠️ OBLIGATOIRE : le nom utilisé dans XHTML
@RequestScoped
public class CatalogueBean {

    @EJB
    private ICatalogueLocal metier;

    private String nom;
    private double prix;
    private int quantite;

    public String ajouter() {
        metier.addProduit(nom, prix, quantite);
        return "listeProduits.xhtml?faces-redirect=true";
    }

    public List<com.catalogue.entities.Produit> getProduits() {
        return metier.getProduits();
    }

    // Getters/setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
}
