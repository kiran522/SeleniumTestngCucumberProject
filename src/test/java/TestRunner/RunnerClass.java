package TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//AbstractTestNGCucumberTests → for TestNG-based frameworks

//@RunWith(Cucumber.class) → for JUnit-based frameworks

@CucumberOptions(
        features = "C:\\Automation\\SeleniumTestNgCucumberProject\\src\\test\\resources\\Registration_Login_PracticeQabrains.feature",
        glue =  {"StepDefinition"},
        monochrome = true
)
public class RunnerClass extends AbstractTestNGCucumberTests {
}
