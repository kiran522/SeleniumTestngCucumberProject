package PageObjectModel;

import Base.DriverTool;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.security.PublicKey;

public class LoginPage_PracticeQabrains extends DriverTool {

    public  LoginPage_PracticeQabrains(WebDriver Bdriver)
    {
        driver = Bdriver;
        PageFactory.initElements(Bdriver, this);

    }

    @FindBy(id = "email")
    public static WebElement EmailID;

    @FindBy(id="password")
    public static WebElement Password;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    public static WebElement LoginBTN;


    public static void FILLEmail(String EmaiLID)
    {
        EmailID.sendKeys(EmaiLID);
    }

    public static void FILLPassword(String PassWord)
    {
        Password.sendKeys(PassWord);
    }

    public static void LOginBTN()
    {
        LoginBTN.click();
    }
}
