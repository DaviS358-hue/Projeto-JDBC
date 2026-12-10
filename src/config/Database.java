package config;


import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Database {
    private static Connection conn;

    public static Connection getConn(){
        if (conn == null) {
          try{
              Properties props = loadProperties();
              return conn = DriverManager.getConnection(props.getProperty("dburl"),props );
          } catch (SQLException e) {
              throw new DbException("Ouve um erro no banco de dados: " + e.getMessage());
          }
        }

        return  conn;
    }

    private static Properties loadProperties(){
        try(FileInputStream fs = new FileInputStream("db.properties")){
            Properties props = new Properties();
            props.load(fs);
            return props;
        } catch (IOException e) {
            throw new DbException("Erro no arquivo properties: " + e.getMessage());
        }

    }
}
