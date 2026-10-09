package org.sebsy.compta.dao.jdbc;

import org.sebsy.compta.dao.PersistenceFailure;
import org.sebsy.compta.infra.Db;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Frontière transactionnelle des DAO JDBC. À COMPLÉTER.
 *
 * Deux problèmes à résoudre :
 *
 *  1. QUI décide de valider. Pas la DAO : une DAO qui commite ne se compose pas, et
 *     créer un bon avec ses lignes de façon atomique devient impossible. La frontière
 *     appartient au cas d'usage, d'où call() et run() ici.
 *
 *  2. COMMENT une DAO rejoint une transaction en cours SANS paramètre Connection, qui
 *     remettrait java.sql dans son contrat public. Indice : une connexion liée au thread.
 */
public final class Tx {

    // TODO : la connexion de la transaction en cours sur ce thread, s'il y en a une.
    // private static final ThreadLocal<Connection> CURRENT = …

    private Tx() {
    }

    @FunctionalInterface
    public interface SqlWork<R> {
        R apply(Connection connection) throws SQLException;
    }

    /** Exécute {@code work} dans une transaction et renvoie son résultat. */
    public static <R> R call(SqlWork<R> work) {
        // TODO : emprunter une connexion, setAutoCommit(false), la publier pour ce thread.
        // TODO : exécuter, puis commit().
        // TODO : en cas d'échec, rollback() explicite AVANT de propager.
        // TODO : dans tous les cas, retirer la connexion du ThreadLocal.
        // TODO : envelopper SQLException dans PersistenceFailure.
        throw new UnsupportedOperationException("TODO TP 03");
    }

    /** Exécute {@code work} dans une transaction, sans résultat. */
    public static void run(SqlWork<Void> work) {
        // TODO
        throw new UnsupportedOperationException("TODO TP 03");
    }

    /**
     * Pour les DAO. Rejoint la transaction du thread s'il y en a une ; sinon emprunte une
     * connexion autonome, en auto-commit.
     */
    static <R> R with(String description, SqlWork<R> work) {
        // TODO : transaction en cours sur ce thread → utiliser SA connexion, sans la fermer
        //        (elle appartient à call()).
        // TODO : sinon → emprunter une connexion dans un try-with-resources.
        // TODO : envelopper SQLException dans PersistenceFailure(description + " failed", e).
        throw new UnsupportedOperationException("TODO TP 03");
    }
}
