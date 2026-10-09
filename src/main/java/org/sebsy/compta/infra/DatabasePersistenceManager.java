package org.sebsy.compta.infra;

import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import javax.xml.crypto.Data;

public final class DatabasePersistenceManager {
    private static final HikariDataSource DATA_SOURCE = build();
    private DatabasePersistenceManager() {
    }


    private static HikariDataSource build(){

        HikariDataSource ds = new HikariDataSource();
        ds.setPoolName("compta-pool");
        ds.setJdbcUrl(Env.required("DB_URL"));
        ds.setUsername(Env.required("DB_USER"));
        ds.setPassword(Env.required("DB_PWD"));
        ds.setMaximumPoolSize(6);
        ds.setConnectionTimeout(5000);
        ds.setLeakDetectionThreshold(5000);
        return ds;
    }
    public static DataSource getDataSource(){
        return DATA_SOURCE;
    }
    public static void closeDatasource(){
        DATA_SOURCE.close();
    }
}
