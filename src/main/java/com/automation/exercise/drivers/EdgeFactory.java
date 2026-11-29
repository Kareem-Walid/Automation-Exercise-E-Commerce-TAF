package com.automation.exercise.drivers;

import com.automation.exercise.utils.dataReader.PropertyReader;
import com.automation.exercise.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

public class EdgeFactory extends AbstractDriver{

    private EdgeOptions getOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");

        applyExecutionTypeOptions(options);

        return options;
    }


        @Override
        public WebDriver createDriver() throws URISyntaxException, MalformedURLException {

        if(PropertyReader.getProperty("EXECUTION_TYPE").equalsIgnoreCase("Local") ||
                PropertyReader.getProperty("EXECUTION_TYPE").equalsIgnoreCase("LocalHeadless")){
                return new EdgeDriver(getOptions());
            }
        else if(PropertyReader.getProperty("EXECUTION_TYPE").equalsIgnoreCase("Remote")){
                return new RemoteWebDriver( new URI("http://"+ remoteHost + ":" + remotePort + "/wd/hub").toURL(),getOptions());

        }else {
                LogsManager.error("Invalid EXECUTION_TYPE: " + PropertyReader.getProperty("EXECUTION_TYPE"));
                throw new IllegalArgumentException("Invalid execution type: " + PropertyReader.getProperty("EXECUTION_TYPE"));
            }

        }
}
