package org.sebsy.compta.domaine;

import java.util.Objects;

public record Adresse(String rue, String codePostal, String ville) {


    public Adresse {
        Objects.requireNonNull(ville,"La ville doit être renseignée");
    }

    public static Adresse ville(String ville){
        return new Adresse(null,null,ville);
    }
    public static Adresse fabrique(String rue,String codePostal){
        return new Adresse(rue,codePostal,"Nantes");
    }
    @Override
    public String toString() {
        return "Adresse{" +
                "rue='" + rue + '\'' +
                ", codePostal='" + codePostal + '\'' +
                ", ville='" + ville + '\'' +
                '}';
    }

}