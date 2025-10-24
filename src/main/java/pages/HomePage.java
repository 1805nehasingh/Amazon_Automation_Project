package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Keys;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.id("twotabsearchtextbox");

    public void searchLaptop(String item) {
        driver.findElement(searchBox).sendKeys(item);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }
}

