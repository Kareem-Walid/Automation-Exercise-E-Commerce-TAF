package com.automation.exercise.utils.dataReader;

import com.automation.exercise.utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.util.Properties;
import java.util.Collection;

public class PropertyReader {


    public static Properties loadProperties() {

        try {
            Properties properties = new Properties();
            Collection<File> propertiesFiles;
            propertiesFiles = FileUtils.listFiles(new File("src/main/resources"), new String[]{"properties"}, true);
            propertiesFiles.forEach(file -> {
                try {
                    properties.load(FileUtils.openInputStream(file));
                } catch (Exception e) {
                    LogsManager.error("Error Loading properties file: ", file.getName(), e.getMessage());
                }
                properties.putAll(System.getProperties());
                System.getProperties().putAll(properties);
            });
            return properties;
        } catch (Exception e) {
            LogsManager.error("Error Loading properties file: ", e.getMessage());
            return null;
        }

    }


    private static final Properties properties = loadProperties();

    public static String getProperty(String key) {
        // أولاً: لو اتبعت من -D في الـ VM options يكسب (للتحكم من الـ command line)
        String value = System.getProperty(key);
        if (value != null) {
            return value;
        }
        // ثانياً: اقرأ من ملف webapp.properties
        if (properties == null) {
            throw new RuntimeException("webapp.properties failed to load");
        }
        value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in webapp.properties");
        }
        return value.trim();
    }


}




