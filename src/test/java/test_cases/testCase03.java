package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.loginPage;

public class testCase03 extends testBase{

    private String loginPassword = "Randompassword@123";
    private String loginEmail = "duy20031710@gmail.com";

    private String wrongPassword = "Randompassword@1234";
    private String wrongEmail = "dduy20031710@gmail.com";



    @Test
    public void runTest(){
        loginPage login_page = new loginPage(driver);
        verifyHomePageUrl();
        verifyHomePageVisible();

        login_page.verifyLoginPage();
        login_page.verifyLogin(wrongEmail, loginPassword);
        verifyErrorMessage();
        //driver.navigate().refresh();
        login_page.verifyLogin(loginEmail, wrongPassword);
        verifyErrorMessage();
    }

    public void verifyErrorMessage(){
        WebElement verifyError = driver.findElement(By.xpath("//p[contains(text(),'Your email or password is incorrect!')]"));
        Assert.assertTrue(verifyError.isDisplayed(),"Error: There's no error message displayed");
        System.out.println("The message: 'Your email or password is incorrect!' is displayed ");
        WebElement emailInput = driver.findElement(By.cssSelector("[data-qa='login-email']"));
        emailInput.clear();
        WebElement pwInput = driver.findElement(By.cssSelector("[data-qa='login-password']"));
        pwInput.clear();
    }




}


