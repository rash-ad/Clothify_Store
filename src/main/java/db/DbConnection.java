package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static DbConnection instance;
    private Connection connection;


    private DbConnection() throws SQLException {
         connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/clothify", "root", "rashpro");
    }
    private  static  DbConnection getInstance() throws SQLException {
        return instance==null?new DbConnection():instance;
    }

    public  Connection getConnection() {
        return connection;

    }
}
