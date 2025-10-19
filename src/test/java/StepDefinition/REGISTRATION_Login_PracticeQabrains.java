package StepDefinition;

import Base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.Assertion;
import org.openqa.selenium.JavascriptExecutor;


import java.time.Duration;

import static Base.BaseClass.*;
import static Base.DriverTool.driver;
import static PageObjectModel.UserAuthentication_PracticeQabrains.LoginBtn;
import static PageObjectModel.UserAuthentication_PracticeQabrains.SignUpBtn;

public class REGISTRATION_Login_PracticeQabrains  {
    BaseClass baseClass = new BaseClass();




    @Given("you are on the PracticeQabrains Website page")
    public void you_are_on_the_practice_qabrains_website_page() {
        baseClass.ReadConfig();
        baseClass.WebDriverIntialize();
        String URL = baseClass.GetProperty("url");
        driver.get(URL);
    }
    @When("you are clicking the registration page")
    public void you_are_clicking_the_registration_page() {
        baseClass.ClassObject();
        userAuthentication_PracticeQabrains.ClickRegistrationBtn();

    }
    @When("fill up the name as {string}")
    public void fill_up_the_name_as(String NAME) {
        baseClass.ClassObject();
        userAuthentication_PracticeQabrains.FillName(NAME);


    }
    @When("Select country as {string}")
    public void select_country_as(String COUNTRY) {
        baseClass.ClassObject();
        WebElement COUNtry = driver.findElement(By.xpath("//select[@id='country']"));
        Select select = new Select(COUNtry);
        select.selectByVisibleText(COUNTRY);


    }
    @When("Select AccountType as {string}")
    public void select_account_type_as(String ACCOUNTTYPE) {
        WebElement ACCOUNTtype = driver.findElement(By.xpath("//select[@id='account']"));
        Select select = new Select(ACCOUNTtype);
        select.selectByVisibleText(ACCOUNTTYPE);

    }
    @When("fillup the Email id as {string}")
    public void fillup_the_email_id_as(String EMAILID) {
        baseClass.ClassObject();
        userAuthentication_PracticeQabrains.FillEmail(EMAILID);

    }
    @When("fill up the password as {string}")
    public void fill_up_the_password_as(String PASSWORD) {
        baseClass.ClassObject();
        userAuthentication_PracticeQabrains.FillPassword(PASSWORD);
        
    }
    @When("fill up the ConfirmPassword as {string}")
    public void fill_up_the_confirm_password_as(String CONFIRMPASSWORD) {
        baseClass.ClassObject();
        userAuthentication_PracticeQabrains.FillConfirmPassword(CONFIRMPASSWORD);
    }
    @When("click on SignUp Btn")
    public void click_on_sign_up_btn() {
        baseClass.ClassObject();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)",SignUpBtn);
        ((JavascriptExecutor)driver).executeScript("arguments[0].click()",SignUpBtn);
    }

    @When("click on Login Btn")
        public void click_on_login_btn() {
        baseClass.ClassObject();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.xpath("//span[@id='remove-toaster']//*[name()='svg']")).click();
        ((JavascriptExecutor)driver).executeScript("arguments[0].click()",LoginBtn);
        }


    @When("enter the Email id as {string}")
    public void enter_the_email_id_as(String EMAilID) {
        baseClass.ClassObject();
        loginPage_PracticeQabrains.FILLEmail(EMAilID);
    }
    @When("enter the password as {string}")
    public void enter_the_password_as(String PASSWOrd) {
        baseClass.ClassObject();
        loginPage_PracticeQabrains.FILLPassword(PASSWOrd);
        loginPage_PracticeQabrains.LOginBTN();

    }
    @Then("validate the sentence as {string}")
    public void validate_the_sentence_as(String string) {
        String Actualtext= driver.findElement(By.xpath("//h2[normalize-space()='Login Successful']")).getText();
        String ExpectedText = "LOGIN SUCCESSFUL";

        Assert.assertEquals("\"The actual text did not match the expected text!\"",ExpectedText,Actualtext);
baseClass.teardown();
    }


    }



