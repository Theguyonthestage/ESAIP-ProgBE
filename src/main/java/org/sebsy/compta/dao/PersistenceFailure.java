package org.sebsy.compta.dao;
//Créez dao.PersistenceFailure extends RuntimeException.
public class PersistenceFailure extends RuntimeException{
    public PersistenceFailure(String message, Throwable cause){
        super(message, cause);
    }
}
