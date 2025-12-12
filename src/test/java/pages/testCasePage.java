package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class testCasePage {

    WebDriver driver;

    By testCaseBtn = By.xpath("//button[contains(text(),'Test Cases')]");
    By testCaseHeader = By.xpath("/b[contains(text(),'Test Cases')]");

    public testCasePage(WebDriver driver){
        this.driver = driver;
    }

    public void verifyTestCasePage(){

        driver.findElement(testCaseBtn).click();
        //WebElement header = driver.findElement(testCaseHeader);
        //Assert.assertTrue(header.isDisplayed(),"Error: The header of Test Case Page is not display!");
        String expectedUrl = "https://automationexercise.com/test_cases";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl,"Error: User wasn't navigated to suitable url!");
    }

}
