package TestCases;

import BaseClass.BaseClass;
import Utility.utility;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.product_Page;
import pages.sideMenu_Page;

import java.io.IOException;

public class SearchProducts extends BaseClass {


    @Test
    public void search() throws IOException {
        HomePage homePage=new HomePage(driver);
        homePage.Assert_SignInExists();
        homePage.searchForProduct(utility.readFromJson("productName"));

        product_Page productPage=new product_Page(driver);
        productPage.productCount();

        sideMenu_Page sideMenuPage=new sideMenu_Page(driver);
        sideMenuPage.Click_Manual();
    }
}
