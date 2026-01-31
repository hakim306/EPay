package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Actions {


    public static WebElement waitForElementClickable(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }


    public static List<WebElement> waitForElementsPresence(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }


    public static boolean isDisplayed(WebDriver driver,By element){
        boolean elementDisplayed=false;
        elementDisplayed=driver.findElement(element).isDisplayed();
        if (elementDisplayed==true){
            System.out.println("element is displayed: "+element);
            return true;
        }else {
            System.out.println("element not displayed: "+element);
            return false;
        }
    }

    public static void Click(WebDriver driver, By element){
        try{
            waitForElementClickable(driver,element);
            driver.findElement(element).click();
        }catch (Exception ex){
            System.out.println("can't click on element: "+element+" :"+ex);
        }
    }

    public static void setText(WebDriver driver, By element, String text){
        try{
            waitForElementClickable(driver,element);
            driver.findElement(element).sendKeys(text);
        }catch (Exception ex){
            System.out.println("can't click on element: "+element+" :"+ex);
        }
    }

    public static int getCount(WebDriver driver,By element){
        int Count=0;
        try{
            waitForElementClickable(driver,element);
           Count= driver.findElements(element).size();

        } catch (Exception e) {
            System.out.println(e);
        }
        return Count;
    }

}
