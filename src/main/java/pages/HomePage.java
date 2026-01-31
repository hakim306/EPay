package pages;

import Actions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage {
    WebDriver driver;
    public HomePage(WebDriver driver){
        this.driver=driver;
    }

    private By SignIn=By.xpath("//span[@class='gh-identity-signed-out-unrecognized']");
    private By searchField=By.xpath("//input[@id='gh-ac']");
    private By searchBtn=By.xpath("//button[@value='Search']");

    public void Assert_SignInExists(){
        Assert.assertEquals(Actions.isDisplayed(driver,SignIn),true);
    }

    public void searchForProduct(String productName){
        Actions.setText(driver,searchField,productName);
        Actions.Click(driver,searchBtn);
    }
}
