package pages;

import Actions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class sideMenu_Page {
    WebDriver driver;
    public sideMenu_Page(WebDriver driver){
        this.driver=driver;
    }

    private By transimission=By.xpath("//div[contains(text(),'Transmission')]");
    private By manual=By.xpath("//li[@name='Transmission']");

    public void Click_Manual(){
        Actions.Click(driver,transimission);
        Actions.Click(driver,manual);
    }

}
