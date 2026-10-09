package org.sebsy.compta.domaine;

import java.util.Objects;

public class Fournisseur {

    private Long id;
    private String name;
    private String adresse;

    protected Fournisseur() {
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Fournisseur that)) return false;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
