package Base;

import PageObjectModel.LoginPage_PracticeQabrains;
import PageObjectModel.UserAuthentication_PracticeQabrains;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass extends DriverTool {

    public static UserAuthentication_PracticeQabrains userAuthentication_PracticeQabrains;
    public static LoginPage_PracticeQabrains loginPage_PracticeQabrains;
    public static Properties prop ;





    public static void ClassObject()
    {
        userAuthentication_PracticeQabrains = new UserAuthentication_PracticeQabrains(driver);
        loginPage_PracticeQabrains = new LoginPage_PracticeQabrains(driver);

    }


    public static void WebDriverIntialize()
    {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    public static void teardown()
    {
        if(driver!=null)
        {
            driver.quit();
        }

    }

    public static void ReadConfig()
    {

        try {
            prop = new Properties();
            FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/Config.properties");
            prop.load(file);
        }
        catch (IOException e){
            e.printStackTrace();
        }
        }

        public static String GetProperty(String key)
        {
            return  prop.getProperty(key);
        }
}
