package core.base;

import io.cucumber.core.options.CucumberOptionsAnnotationParser;
import io.cucumber.core.runner.Runner;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Arrays;

public class BaseActions {
    public static WebDriver driver;
    public BaseActions() {

    }

    @BeforeAll
    public static void setUpConfig(){

    }

    @Before
    public void setUp(){
        this.driver = getBrowser("FIREFOX");
        new NodeManager(this.driver);
    }

    private WebDriver getBrowser (String browser){

        switch (browser.toLowerCase()) {
            case ("firefox") : {
                return new FirefoxDriver();
            }

            case ("edge") : {
                return new EdgeDriver();
            }
        }
        return new ChromeDriver();
    }

    @After
    public void tearDown(){
        if (driver != null) {
            this.driver.quit();
        }
    }
}
