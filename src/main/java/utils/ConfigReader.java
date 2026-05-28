package utils;

import constants.FrameworkConstants;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    static Properties properties;

    static {

        properties = new Properties();

        try {

            FileInputStream fis =
                    new FileInputStream(
                            FrameworkConstants
                                    .CONFIG_FILE_PATH);

            properties.load(fis);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static String get(String key) {

        return properties.getProperty(key);
    }
}