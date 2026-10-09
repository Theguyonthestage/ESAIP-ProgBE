package org.sebsy.compta.dao;

import org.sebsy.compta.domaine.Fournisseur;

import java.security.PublicKey;

//Créez l'interface dao.FournisseurDao avec : parId, parNom, parVille, toutes, creer, renommer, supprimer.
// Contrainte de conception, valable sur tout le corpus : aucun type java.sql,
// aucun throws SQLException, aucune chaîne SQL dans cette interface. Optional pour les recherches unitaires.
public interface FournisseurDao {
    // since it will be searching it should return some object. I think It should be an abstract object, not sure.
    public Fournisseur parId();
    public Fournisseur parNom();
    public Fournisseur parVille();
    public Fournisseur toutes();
    public boolean creer();
    public boolean renomer();
    public boolean supprimer();


}
