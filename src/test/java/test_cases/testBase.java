package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class testBase {

    public WebDriver driver;


    JavascriptExecutor js = (JavascriptExecutor) driver;

    public void handStarupPopUp(){

        try{
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

            WebElement closeBtn = shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Consent')]")));
            closeBtn.click();
            System.out.println("The ads pop up is closed!");

        }catch (Exception e){
            System.out.println("There's no such pop ads element");
        }
    }


    @BeforeMethod
    public void setup(){

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://automationexercise.com");
        handStarupPopUp();

    }
    @AfterMethod
    public void tearDown(){

        if(driver != null)
            driver.quit();

    }
    public void verifyHomePageUrl(){

        String expectedUrl = "https://automationexercise.com/";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(expectedUrl, actualUrl, "Error: Current Url is wrong!");

    }
    public void verifyHomePageVisible(){

        WebElement verifyLogo = driver.findElement(By.cssSelector("img[src*='logo.png']"));
        Assert.assertTrue(verifyLogo.isDisplayed(),"Error: Home page is invisible");

    }


}
