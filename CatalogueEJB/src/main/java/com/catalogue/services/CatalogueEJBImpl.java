package com.catalogue.services;

import com.catalogue.entities.Produit;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless(name = "CATALOGUE")
public class CatalogueEJBImpl implements ICatalogueLocal, ICatalogueRemote {

    @PersistenceContext(unitName = "UP_CATALOGUE")
    private EntityManager em;

    @Override
    public void addProduit(String nom, double prix, int quantite) {
        Produit p = new Produit(nom, prix, quantite);
        em.persist(p);     // Enregistrer dans MySQL
        System.out.println("Produit ajouté en BD : " + nom);
    }

    @Override
    public List<Produit> getProduits() {
        return em.createQuery("SELECT p FROM Produit p", Produit.class)
                .getResultList();
    }
}
