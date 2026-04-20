package festival.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;


public class JDBCUtils {
    private final Properties props;
    private static final Logger logger = LogManager.getLogger(JDBCUtils.class);
    public JDBCUtils(){
        try(InputStream inputStream = getClass().getClassLoader().getResourceAsStream("db.properties")){
            this.props = new Properties();
            if(inputStream == null){
                throw new RuntimeException("File 'db.properties' not found.");
            }
            props.load(inputStream);
        }catch(IOException e){
            throw new RuntimeException("Error loading 'db.properties.'", e);
        }
    }
    public Connection getConnection(){
        String url = props.getProperty("jdbc.url");
        String user = props.getProperty("jdbc.user");
        String pass = props.getProperty("jdbc.password");
        try{
            Connection connection = DriverManager.getConnection(url, user, pass);
            logger.info("Connection established to database.");
            return connection;
        }catch (SQLException e){
            logger.error("Error connecting to the database.", e);
            throw new RuntimeException("Error connecting to the database.", e);
        }
    }


}
