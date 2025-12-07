package com.catalogue.services;

import com.catalogue.entities.Produit;
import jakarta.ejb.Remote;
import java.util.List;

@Remote
public interface ICatalogueRemote {

    void addProduit(String nom, double prix, int quantite);

    List<Produit> getProduits();
}
