package com.ninza.hrm.api.genericutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class DataBaseUtility {
    
    // Static Variables
    private static Connection conn = null;
    private static ResultSet result = null;
    
    // Non-static DB connection object
    private Connection con;
    
    private FileUtility fLib = new FileUtility();

    /**
     * Establish DB connection with direct parameters
     */
    public void getDbConnection(String url, String username, String password) throws SQLException {
        DriverManager.registerDriver(new Driver());
        con = DriverManager.getConnection(url, username, password);
        conn = con; // Sync with static connection
    }

    /**
     * Establish DB connection using property file
     * @throws Throwable 
     */
    public void connectToDB() throws Throwable {
        DriverManager.registerDriver(new Driver());
        con = DriverManager.getConnection(
                fLib.getDataFromPropertiesFile("db_url"),
                fLib.getDataFromPropertiesFile("db_username"),
                fLib.getDataFromPropertiesFile("db_password")
        );
        conn = con;
    }

    /**
     * Close DB connection
     */
    public void closeDBConnection() {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {}
    }

    /**
     * Execute Select Query (Returns ResultSet)
     */
    public ResultSet executeSelectQuery(String query) throws SQLException {
        return con.createStatement().executeQuery(query);
    }

    /**
     * Execute Insert / Update / Delete Query
     */
    public int executeNonSelectQuery(String query) throws SQLException {
        return con.createStatement().executeUpdate(query);
    }

    /**
     * Execute Query - Static
     */
    public static ResultSet executeQuery(String query) {
        try {
            result = conn.createStatement().executeQuery(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * Verify Data in DB table & return matched data
     */
    public static String executeQueryVerifyAndGetData(String query, int columnIndex, String expectedData) throws SQLException {

        result = conn.createStatement().executeQuery(query);
        boolean flag = false;

        while (result.next()) {
            String actualData = result.getString(columnIndex);
            if (actualData.equals(expectedData)) {
                flag = true;
                break;
            }
        }

        if (flag) {
            System.out.println(expectedData + " ===> Data verified in database table");
            return expectedData;
        } else {
            System.out.println(expectedData + " ===> Data not found in database table");
            return null;
        }
    }
}




/*
 * package com.ninza.hrm.api.genericutility;
 * 
 * import java.sql.Connection; 
 * import java.sql.DriverManager; 
 * import java.sql.ResultSet;
 *  import java.sql.SQLException;
 *   import java.sql.Statement;
 * 
 * import com.mysql.jdbc.Driver;
 * 
 * public class DataBaseUtility {
 * 
 * Static Connection conn = null;
 *  Static Resultset result = null; Static
 * FileUtility fLib = new FileUtility(); 
 * Connection con;
 * 
 * public void getDbconnection(String url , String username , String password) throws Throwable { 
 * try { 
 * Driver driver = new Driver();
 * 
 * DriverManager.registerDriver(driver);
 * 
 * con= DriverManager.getConnection(url, username, password);
 * 
 * }catch(Exception e) {
 * 
 * }
 *  }
 * 
 * 
 * public void connectToDB() throws Throwable { 
 * try { 
 * Driver driver = new Driver();
 * 
 * DriverManager.registerDriver(driver);
 * 
 * con= DriverManager.getConnection(fLib.get, "tigerroot", "tigerroot");
 * 
 * }catch(Exception e) { 
 * e.printStackTrace(); 
 * } 
 * }
 * 
 * public void closeDbconnection() throws Throwable { 
 * try { 
 * con.close();
 * }catch(Exception e) {
 * 
 * } 
 * }
 * 
 * public ResultSet executeConSelectQuery(String query) throws Throwable {
 * ResultSet result = null;
 *  try {
 *   Statement stat = con.createStatement(); 
 *   result = stat.executeQuery(query);
 *    } catch(Exception e) {
 * 
 * } 
 * return result;
 *  }
 * 
 * public int executeNonSelectQuery(String query) throws Throwable {
 *  int result = 0; 
 *  try { 
 *  Statement stat = con.createStatement();
 *   result = stat.executeUpdate(query); } catch(Exception e) {
 * 
 * } 
 * return result; 
 * }
 * 
 * 
 * public static Resultset exexuteQuery(String query) { 
 * try {
 * 
 * //execute the query result = conn.createStatement().executeQuery(query);
 * return result;
 * 
 * } catch (SQLException e) { e.printStackTrace(); } finally {
 * 
 * } return result; }
 * 
 * public static String executeQueryVerifyAndGetData(String query, int
 * columnName, String expectedData) { boolean flag = false; result =
 * conn.createStatement().executeQuery(query);
 * 
 * while(result.next()) { if(result.getString(columnName).equals(expectedData))
 * { flag = true; break; } } if(flag) { System.out.println(expectedData +
 * "=====> Data verified in data base table"); return expectedData;
 * 
 * } else { System.out.println(expectedData +
 * "=====> Data not verified in data base table"); return expectedData;
 * 
 * }
 * 
 * } }
 */