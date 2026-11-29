package com.automation.exercise.utils;

import com.automation.exercise.utils.dataReader.PropertyReader;

public class OSUtils {

    public enum OS {WINDOWS,LINUX,MAC,OTHER}

    public static OS getCurrentOS() {

        String osName = PropertyReader.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) return OS.WINDOWS;
        else if (osName.contains("nix ")) return OS.LINUX;
        else if (osName.contains("mac")) return OS.MAC;
        else return OS.OTHER;

    }

}
