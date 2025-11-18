package org.example.infra;

import com.mysql.cj.jdbc.MysqlDataSource;
import javax.sql.DataSource;

//Clase singleton provee un DataSource.

public class DataSourceProvider {
    private static DataSource ds;

    public static DataSource get() {
        if (ds == null) {
            MysqlDataSource mds = new MysqlDataSource();
            mds.setURL("jdbc:mysql://localhost:3306/libreria_db");
            mds.setUser("root");
            mds.setPassword("user123");
            ds = mds;
        }
        return ds;
    }
}