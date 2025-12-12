package test_cases;

import org.testng.annotations.Test;
import pages.testCasePage;

public class testCase07 extends testBase{
    @Test
    public void run(){

        verifyHomePageUrl();
        verifyHomePageVisible();
        testCasePage tcPage = new testCasePage(driver);

        tcPage.verifyTestCasePage();



    }

}
