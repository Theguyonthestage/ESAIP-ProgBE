package org.sebsy.compta.infra;

public final class Env {
    private Env() {
    }

    public static String required(String name) {
        String value = System.getenv(name);
        if (null == value || value.isBlank()) {
           throw new IllegalStateException(
                   """
                           La variable d'environnement "%s" inexistante
                           """.formatted(name)
           );

        }
        return value;
    }
}