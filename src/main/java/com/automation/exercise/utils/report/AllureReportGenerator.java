package com.automation.exercise.utils.report;

import com.automation.exercise.utils.OSUtils;
import com.automation.exercise.utils.TerminalUtils;
import com.automation.exercise.utils.TimeManager;
import com.automation.exercise.utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static com.automation.exercise.utils.dataReader.PropertyReader.getProperty;
import static com.automation.exercise.utils.report.AllureConstants.HISTORY_FOLDER;
import static com.automation.exercise.utils.report.AllureConstants.RESULTS_HISTORY_FOLDER;

public class AllureReportGenerator {



    public static void generateReports(boolean isSingleFile) {
        Path outputFolder = isSingleFile ? AllureConstants.REPORT_PATH : AllureConstants.FULL_REPORT_PATH;
        List<String> command = new ArrayList<>(List.of(
                AllureBinaryManager.getExecutable().toString(),
                "generate",
                AllureConstants.RESULTS_FOLDER.toString(),
                "-o", outputFolder.toString(),
                "--clean"
        ));
        if (isSingleFile) command.add("--single-file");
        TerminalUtils.executeTerminalCommand(command.toArray(new String[0]));
    }


    public static void openReport(String reportFileName) {

        if (!getProperty("EXECUTION_TYPE").toLowerCase().contains("local")) return;
        if (!getProperty("OPEN_REPORT").equalsIgnoreCase("true")) return;

        Path reportPath = AllureConstants.REPORT_PATH.resolve(reportFileName);
        switch (OSUtils.getCurrentOS()) {
            case WINDOWS -> TerminalUtils.executeTerminalCommand("cmd.exe", "/c", "start", "", reportPath.toString());
            case MAC, LINUX -> TerminalUtils.executeTerminalCommand("open", reportPath.toString());
            default -> LogsManager.warn("Opening Allure Report is not supported on this os.");
        }
    }

    public static void copyHistory() {

        try {
            if (HISTORY_FOLDER.toFile().exists()) {
                FileUtils.copyDirectory(HISTORY_FOLDER.toFile(), RESULTS_HISTORY_FOLDER.toFile());
            } else {
                LogsManager.info("No previous Allure history found (first run).");
            }
        } catch (Exception e) {
            LogsManager.error("Error copying history files", e.getMessage());
        }
    }


    public static String renameReport() {

        String newFileName = AllureConstants.REPORT_PREFIX + TimeManager.getTimeStamp() + AllureConstants.REPORT_EXTENSION;
        com.automation.exercise.FileUtils.renameFile(AllureConstants.REPORT_PATH.resolve(AllureConstants.INDEX_HTML).toString(), newFileName);
        return newFileName;
    }

}
