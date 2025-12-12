package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class productPage extends base{

    public static int counter = 0;

    By productBtn = By.cssSelector("a[href='/products']");
    By listProductHeader = By.xpath("//h2[contains(text(),'All Products')]");
    By productNameInput = By.cssSelector("#search_product");
    By searchBtn = By.cssSelector("#submit_search");
    By searchedHeader = By.xpath("//h2[contains(text(),'Searched Products')]");
    By productDisplayed = By.cssSelector(".features_items .col-sm-4");


    public productPage(WebDriver driver){
        super(driver);
    }

    public void verifyProductPage(){

        driver.findElement(productBtn).click();
        String actualUrl = driver.getCurrentUrl();
        String expectedUrl = "https://automationexercise.com/products";
        Assert.assertEquals(actualUrl, expectedUrl,"Error: User wasn't navigated to product page!");
    }
    public void verifyListProduct(){
        WebElement header = driver.findElement(listProductHeader);
        String actualHeader = header.getText();
        //String expectedHeader = "ALL PRODUCTS";
        Assert.assertEquals(actualHeader,"ALL PRODUCTS","Error: The header of list product is not displayed exactly! ");

        List<WebElement> productList = driver.findElements(productDisplayed);

        System.out.println("The total products can find: "+ productList.size());

        Assert.assertTrue(productList.size() > 0, "Error: The list product is not displayed!");
    }

    public void verifySearch(String productName){

        WebElement productInput = driver.findElement(productNameInput);
        productInput.sendKeys(productName);
        driver.findElement(searchBtn).click();
        WebElement header = driver.findElement(searchedHeader);
        String actualHeader = header.getText();
        Assert.assertEquals(actualHeader,"SEARCHED PRODUCTS","Error: The searched products's header is not displayed!");
        List<WebElement> productListedAfterSearched = driver.findElements(productDisplayed);
        Assert.assertTrue(productListedAfterSearched.size()>0,"Error: Products are not displayed exactly!");

    }

    public void verifyClickAddToCart(int id) {


        WebElement productImage = driver.findElement(By.cssSelector("img[src*='/get_product_picture/" + id + "']"));
        hoverElement(productImage);

        By buttonSelector = By.cssSelector(".product-overlay a[data-product-id='" + id + "']");
        WebElement btn = driver.findElement(buttonSelector);


        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", btn);
        counter++;

        // --- Phần xử lý Popup Continue Shopping ---
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement continueBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Continue Shopping']")));
            continueBtn.click();
        } catch (Exception e) {
            System.out.println("Error!!!");

        }

    }




}
