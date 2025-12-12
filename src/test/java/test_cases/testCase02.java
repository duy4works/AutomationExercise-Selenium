package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.loginPage;


public class testCase02 extends testBase{

    public String loginPassword = "Randompassword@123";
    public String loginEmail = "duy20031710@gmail.com";


    @Test
    public void runTestCase(){
        loginPage login_Page = new loginPage(driver);
        verifyUrl();
        login_Page.verifyLoginPage();
        login_Page.verifyLogin(loginEmail, loginPassword);

    }

    public void verifyUrl(){
        verifyHomePageUrl();
        verifyHomePageVisible();

    }




}
