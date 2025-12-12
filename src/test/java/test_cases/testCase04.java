package test_cases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.loginPage;

public class testCase04 extends testBase{

    @Test
    public void runTest(){
        loginPage login_page = new loginPage(driver);
        verifyHomePageUrl();
        verifyHomePageVisible();
        login_page.verifyLoginPage();
        login_page.loginSuccessful();
        verifylogOut();


    }
    public void verifylogOut(){
        driver.findElement(By.cssSelector("a[href='/logout']")).click();
        String acutalUrl = driver.getCurrentUrl();
        String expectedUrl = "https://automationexercise.com/login";
        Assert.assertEquals(acutalUrl, expectedUrl,"Error: after logout user didn't navigate to login page");


    }



}
