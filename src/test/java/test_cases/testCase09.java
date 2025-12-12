package test_cases;


import org.testng.annotations.Test;
import pages.productPage;

public class testCase09 extends testBase{

    String productname = "shirt";

    @Test
    public void run(){

        verifyHomePageUrl();
        verifyHomePageVisible();
        productPage product_page = new productPage(driver);

        product_page.verifyProductPage();
        product_page.verifyListProduct();

        product_page.verifySearch(productname);
    }

}
