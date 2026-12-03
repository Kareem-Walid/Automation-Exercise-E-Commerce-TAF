package com.automation.exercise.drivers;

import com.automation.exercise.utils.dataReader.PropertyReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chromium.ChromiumOptions;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URISyntaxException;

public abstract class AbstractDriver {

        protected final String remoteHost = PropertyReader.getProperty("remoteHost");
        protected final String remotePort = PropertyReader.getProperty("remotePort");

        protected final File haram_Extension  = new File("src/main/resources/extentions/PordaAI.crx");

        public abstract WebDriver createDriver() throws URISyntaxException, MalformedURLException;

        protected void applyExecutionTypeOptions(ChromiumOptions<?> options) {
                blockAds(options);
                switch (PropertyReader.getProperty("EXECUTION_TYPE").toLowerCase()) {
                        //case "local" -> options.addExtensions(haram_Extension);
                        case "localheadless" -> {
                                //options.addExtensions(haram_Extension);
                                options.addArguments("--headless=new", "--window-size=1920,1080");
                        }
                        case "remote" ->
                                options.addArguments("--headless=new", "--window-size=1920,1080",
                                "--disable-gpu", "--disable-extensions");
                }
        }


        protected void blockAds(ChromiumOptions<?> options) {
                options.addArguments("--host-resolver-rules="
                        + "MAP *.googlesyndication.com 127.0.0.1, "
                        + "MAP *.doubleclick.net 127.0.0.1, "
                        + "MAP *.googleadservices.com 127.0.0.1, "
                        + "MAP *.adtrafficquality.google 127.0.0.1, "
                        + "MAP *.fundingchoicesmessages.google.com 127.0.0.1");
        }

}
