package com.automation.exercise.utils;

import com.automation.exercise.utils.logs.LogsManager;

import java.io.IOException;

public class TerminalUtils {



    public static void executeTerminalCommand(String ... commandParts) {

        try {
            Process process = Runtime.getRuntime().exec(commandParts);
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                LogsManager.error("Command failed with exit code: " + exitCode);
            }

        } catch (IOException | InterruptedException e) {
            LogsManager.error("Failed to execute terminal command: " + String.join(" ", commandParts), e.getMessage());
        }
    }


}
