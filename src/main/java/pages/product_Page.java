package pages;

import Actions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class product_Page {
    WebDriver driver;
    public product_Page(WebDriver driver){
        this.driver=driver;
    }


    private final By products=By.xpath("//div[@id='srp-river-results']//div[@class='su-card-container__media']");

    public void productCount(){
       Actions.waitForElementsPresence(driver,products);

        System.out.println("Total products found: " + Actions.getCount(driver,products));
    }
}
