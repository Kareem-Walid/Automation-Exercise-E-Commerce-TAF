package com.automation.exercise.utils.report;

import com.automation.exercise.media.ScreenRecordManager;
import com.automation.exercise.utils.logs.LogsManager;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static com.automation.exercise.utils.dataReader.PropertyReader.getProperty;
import static org.apache.logging.log4j.core.config.Configurator.reconfigure;

public class AllureAttachmentManager {


    public static void attachScreenshot(String name, String path) {
        Path screenshot = Path.of(path);
        if (!Files.exists(screenshot)) {
            LogsManager.error("Screenshot not found: " + path);
            return;
        }
        try (InputStream is = Files.newInputStream(screenshot)) {
            Allure.addAttachment(name, "image/png", is, "png");
        } catch (Exception e) {
            LogsManager.error("Error attaching screenshot", e.getMessage());
        }
    }



    public static void attachLogs() {
        try {
            LogManager.shutdown();
            File logFile = new File(LogsManager.LOGS_PATH + File.separator + "logs.log");
            ((LoggerContext) LogManager.getContext(false)).reconfigure();

            if (logFile.exists() && logFile.length() > 0) {
                Allure.addAttachment("Logs", "text/plain", Files.readString(logFile.toPath()));
            }

        } catch (Exception e) {
            LogsManager.error("Error attaching logs", e.getMessage());
        }

    }


    public static void attachRecords(String testMethodName) {
        if (getProperty("recordTests").equalsIgnoreCase("true")) {

            try {
                File record = new File(ScreenRecordManager.RECORDINGS_PATH + testMethodName);
                if (record != null && record.getName().endsWith(".mp4")) {
                    Allure.addAttachment(testMethodName, "video/mp4", Files.newInputStream(record.toPath()), ".mp4");
                }

            } catch (Exception e) {
                LogsManager.error("Error attaching records", e.getMessage());
            }
        }

    }



}



