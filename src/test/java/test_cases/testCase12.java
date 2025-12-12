package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import pages.productPage;

public class testCase12 extends testBase{
//    Test Case 12: Add Products in Cart
//1. Launch browser
//2. Navigate to url 'http://automationexercise.com'
//            3. Verify that home page is visible successfully
//4. Click 'Products' button
//5. Hover over first product and click 'Add to cart'
//            6. Click 'Continue Shopping' button
//7. Hover over second product and click 'Add to cart'
//            8. Click 'View Cart' button
//9. Verify both products are added to Cart
//10. Verify their prices, quantity and total price



    @Test
    public void run(){

        verifyHomePageUrl();
        verifyHomePageVisible();

        productPage product_Page = new productPage(driver);
        product_Page.verifyProductPage();

        By imgProduct1 = By.cssSelector("img[src='/get_product_picture/1']");
        By imgProduct2 = By.cssSelector("img[src='/get_product_picture/2']");
        WebElement product1 = driver.findElement(imgProduct1);
        WebElement product2 = driver.findElement(imgProduct2);


        //WebElement btnProduct2 = driver.findElement(By.cssSelector("a[data-product-id='2']"));

        product_Page.hoverElement(product1);
        WebElement btnProduct1 = driver.findElement(By.cssSelector("div.product-overlay a[data-product-id='1']"));
        product_Page.verifyClickAddToCart(btnProduct1);
        product_Page.hoverElement(product2);
        WebElement btnProduct2 = driver.findElement(By.cssSelector("div.product-overlay a[data-product-id='2']"));
        product_Page.verifyClickAddToCart(btnProduct2);


    }

}

