package test_cases;

import org.testng.annotations.Test;
import pages.productPage;

public class testCase08 extends testBase{
    //Test Case 8: Verify All Products and product detail page:
    @Test
    public void run(){

        verifyHomePageUrl();
        verifyHomePageVisible();
        productPage product_page = new productPage(driver);
        product_page.verifyProductPage();
        product_page.verifyListProduct();

    }


}
