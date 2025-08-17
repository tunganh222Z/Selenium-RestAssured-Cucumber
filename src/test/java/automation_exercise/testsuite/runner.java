package automation_exercise.testsuite;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/automation_exercise",
        glue = {
                "automation_exercise.steps",
                "core.base"
        },
        plugin = {
                "pretty",
//                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        tags = "@testHelloWorld"
)
public class runner extends AbstractTestNGCucumberTests {
}
