package utils;

import java.io.InputStream;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class to read configuration properties from config.properties.
 */
public class ConfigReader {

    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties file not found in classpath");
            }
            properties.load(input);
            logger.info("Loaded config.properties successfully.");
        } catch (Exception e) {
            logger.error("Unable to load config.properties", e);
            throw new RuntimeException("config.properties not loaded: " + e.getMessage(), e);
        }
    }

    // ===== Credentials =====
    public static String getUserEmail() {
        return getRequiredProperty("userEmail");
    }

    public static String getPassword() {
        return getRequiredProperty("password");
    }

    // ===== Authorization =====
    public static String getAuthorizationToken() {
        return getRequiredProperty("Authorization");
    }

    // ===== Base URI =====
    public static String getBaseUri() {
        String uri = getRequiredProperty("baseUri");
        return uri.endsWith("/") ? uri.substring(0, uri.length() - 1) : uri;
    }

    // ===== Test Data =====
    public static String getuserName() {
        return getRequiredProperty("userName");
    }

    public static String getValidResetToken() {
        return getRequiredProperty("validResetToken");
    }
    
    public static String getfollowUser() {
        return getRequiredProperty("followUser");
    }
    public static String getauthor() {
        return getRequiredProperty("author");
    }
    public static String gettag() {
        return getRequiredProperty("tag");
    }

    // ===== Internal Helper =====
    private static String getRequiredProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Missing required property: " + key);
        }
        return value;
    }
}
