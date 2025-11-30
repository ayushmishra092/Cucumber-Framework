package hooks;

import base.BaseTest;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import utills.ExtentManager;

import java.io.IOException;
import java.util.Properties;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) throws IOException {
        BaseTest.initDriver();
        Properties cfg = BaseTest.getConfig();
        ExtentManager.init(cfg.getProperty("reportDir", "reports"));
        ExtentManager.startTest(scenario.getName());
        ExtentManager.info("Scenario started: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        ExtentManager.info("Scenario finished: " + scenario.getStatus());
        BaseTest.quitDriver();
        ExtentManager.flush();
    }
}