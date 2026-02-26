package org.techhub.dbconfig;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

public class DBInitialize {

    protected Connection conn;
    protected PreparedStatement stmt;
    protected ResultSet rs;

    public DBInitialize() {
        try {
            Properties p = new Properties();

            // Load from classpath (src/main/resources)
            InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream("db.properties");

            if (is == null) {
                throw new RuntimeException("db.properties not found in classpath");
            }

            // ✅ FIX HERE
            p.load(is);

            String driver = p.getProperty("driver");
            String url = p.getProperty("url");
            String username = p.getProperty("username");
            String password = p.getProperty("password");

            Class.forName(driver);
            conn = DriverManager.getConnection(url, username, password);

            System.out.println("✅ Database connected successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new DBInitialize();
    }
}
