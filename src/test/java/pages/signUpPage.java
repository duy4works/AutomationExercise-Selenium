package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class signUpPage {

    WebDriver driver;



    String timestamp = String.valueOf(System.currentTimeMillis());
    String autoEmail = "mailduy" + timestamp + "@gmail.com";
    String name = "duy123";

    By nameBox = By.name("name");
    By passwordBox = By.cssSelector("input[data-qa='signup-email']");
    By signUpBtn = By.cssSelector("[data-qa='signup-button']");

    public signUpPage(WebDriver driver){
        this.driver = driver;
    }


    public void verifySignUpPage(){
        WebElement btnLogin = driver.findElement(By.cssSelector("a[href='/login']"));
        btnLogin.click();
        WebElement header = driver.findElement(By.xpath("//h2[contains(text(),'New User Signup')]"));
        System.out.println(header.getText());
        Assert.assertTrue(header.isDisplayed(), "Error: The Sign up new user is not visible!");
    }


    public void SignupSuccessful(){
        WebElement nameBox = driver.findElement(By.name("name"));
        nameBox.sendKeys(name);
        WebElement passwordBox = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
        passwordBox.sendKeys(autoEmail);
        WebElement signupBtn = driver.findElement(By.cssSelector("[data-qa='signup-button']"));
        signupBtn.click();
        WebElement headerEnterData = driver.findElement(By.xpath("//b[contains(text(),'Enter Account Information')]"));
        System.out.println(headerEnterData.getText());
        Assert.assertTrue(headerEnterData.isDisplayed(), "Error: Can't verify the header!");

    }
    public void verifySignUp(String newName,String email){

        driver.findElement(nameBox).sendKeys(newName);
        driver.findElement(passwordBox).sendKeys(email);
        driver.findElement(signUpBtn).click();
        WebElement errorMessage = driver.findElement(By.xpath("//*[contains(text(),'Email Address already exist!')]"));
        Assert.assertTrue(errorMessage.isDisplayed(),"Error: The error message didn't display! ");

    }






}
