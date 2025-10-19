package PageObjectModel;

import Base.DriverTool;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserAuthentication_PracticeQabrains extends DriverTool {



    public  UserAuthentication_PracticeQabrains(WebDriver Bdriver)
    {
    driver = Bdriver;
    PageFactory.initElements(Bdriver, this);

    }

@FindBy(xpath = "//span[normalize-space()='Registration']")
   public static WebElement RegistrationBtn;

    @FindBy(id="name")
    public static WebElement Name;

    @FindBy(id = "email")
    public static WebElement Email;

    @FindBy(id = "password")
    public static WebElement Password;

    @FindBy(id = "confirm_password")
    public static WebElement ConfirmPassword;

    @FindBy(xpath = "//button[normalize-space()='Signup']")
    public static WebElement SignUpBtn;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    public static WebElement LoginBtn;



    public static void ClickRegistrationBtn()
    {
        RegistrationBtn.click();
    }

    public static void FillName(String name)
    {
        Name.sendKeys(name);
    }

    public static void FillEmail(String Emailname)
    {
        Email.sendKeys(Emailname);
    }

    public static void FillPassword(String PAssword)
    {
        Password.sendKeys(PAssword);
    }

    public static void FillConfirmPassword(String COnfirmPassword)
    {
        ConfirmPassword.sendKeys(COnfirmPassword);
    }

    public static void SignUpbtn()
    {
        SignUpBtn.click();
    }

    public static void LoginBtn()
    {
        LoginBtn.click();
    }




}
