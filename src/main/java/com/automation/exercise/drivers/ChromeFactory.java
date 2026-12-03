package com.automation.exercise.drivers;

import com.automation.exercise.utils.dataReader.PropertyReader;
import com.automation.exercise.utils.logs.LogsManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class ChromeFactory extends AbstractDriver {


    private ChromeOptions getOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        Map<String, Object> prefs = new HashMap<>();
        String userDir = System.getProperty("user.dir");

        // In case u run on Windows
        //if (System.getProperty("os.name").toLowerCase().contains("win")) {
       // String downloadPath = Paths.get(userDir, "src", "test", "resources", "downloads").toString();

        // In case u run on Linux
        String downloadPath = userDir
                + File.separator + "src"
                + File.separator + "test"
                + File.separator + "resources"
                + File.separator + "downloads";


        prefs.put("profile.default_content_settings.popups", 0);
        prefs.put("download.prompt_for_download",false);
        prefs.put("download.default_directory",downloadPath);
        options.setExperimentalOption("prefs",prefs);
        options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
        options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS,true);
        options.setCapability(CapabilityType.UNHANDLED_PROMPT_BEHAVIOUR,UnexpectedAlertBehaviour.IGNORE);
        options.setCapability(CapabilityType.ENABLE_DOWNLOADS,true);
        options.setAcceptInsecureCerts(true);
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);


        applyExecutionTypeOptions(options);
        options.setAcceptInsecureCerts(true);
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        return options;
    }



    @Override
    public WebDriver createDriver() throws URISyntaxException, MalformedURLException {
        if(PropertyReader.getProperty("EXECUTION_TYPE").equalsIgnoreCase("Local") ||
                PropertyReader.getProperty("EXECUTION_TYPE").equalsIgnoreCase("LocalHeadless")){


            return new ChromeDriver(getOptions());
        }
        else if(PropertyReader.getProperty("EXECUTION_TYPE").equalsIgnoreCase("Remote")){
            return new RemoteWebDriver(
                    new URI("https://"+ remoteHost + ":" + remotePort + "/wd/hub").toURL(),getOptions());
        }else {
            LogsManager.error("Invalid EXECUTION_TYPE: " + PropertyReader.getProperty("EXECUTION_TYPE"));
            throw new IllegalArgumentException("Invalid execution type: " + PropertyReader.getProperty("EXECUTION_TYPE"));
        }

    }

}