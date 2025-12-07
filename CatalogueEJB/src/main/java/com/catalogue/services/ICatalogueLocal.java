package com.catalogue.services;

import com.catalogue.entities.Produit;
import jakarta.ejb.Local;

import java.util.List;

@Local
public interface ICatalogueLocal {
    void addProduit(String nom, double prix, int qte);

    List<Produit> getProduits();
}
