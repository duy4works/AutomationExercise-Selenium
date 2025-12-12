package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class loginPage {

    WebDriver driver;
    public static String authName = "duy123";
    public static String authPw = "Randompassword@123";
    public static String authEmail = "duy20031710@gmail.com";

    By emailInput = By.cssSelector("[data-qa='login-email']");
    By pwInput = By.cssSelector("[data-qa = 'login-password']");
    By loginBtn = By.cssSelector("[data-qa='login-button']");
    String expectedText = "Logged in as duy123";


    public loginPage(WebDriver driver){
        this.driver = driver;
    }

    public void verifyLoginPage(){

        driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
        WebElement verifyLoginHeader = driver.findElement(By.xpath("//h2[contains(text(),'Login to your account')]"));
        Assert.assertTrue(verifyLoginHeader.isDisplayed(),"Error: Login page is invisible!");

    }
    public void verifyLogin(String email, String pw){

        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(pwInput).sendKeys(pw);
        driver.findElement(loginBtn).click();


    }
    public void loginSuccessful(){
        driver.findElement(emailInput).sendKeys(authEmail);
        driver.findElement(pwInput).sendKeys(authPw);
        driver.findElement(loginBtn).click();
        WebElement verifySignUpComplete = driver.findElement(By.xpath("//*[contains(text(),'Logged in as ')]"));
        String actualText = verifySignUpComplete.getText();
        Assert.assertEquals(actualText, expectedText, "Error: !!!");
    }


}
