package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    Properties prop;

    public ConfigReader() {

        try {

            prop = new Properties();

            FileInputStream fis =
                    new FileInputStream(
                            "src/test/resources/config.properties");

            prop.load(fis);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public String getBaseUrl() {

        return prop.getProperty("baseUrl");
    }

    public String getUsername() {

        return prop.getProperty("username");
    }

    public String getPassword() {

        return prop.getProperty("password");
    }
}