/*
 * Name: Dustin Peukert
 * Date: 5/3/26
 *
 * This class handles connecting to a SQLite database.
 * If the database does not already exist, SQLite will create it.
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLiteDatabase {
    public static Connection connect(String database) {
        String url = "jdbc:sqlite:" + database;
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return conn;
    }
}