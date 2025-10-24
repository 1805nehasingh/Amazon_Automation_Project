package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

  
    By cartBtn = By.xpath("//a[@id='nav-cart']");

  


    By quantityDropdown = By.xpath("//button[@class='a-declarative']");
   // By deleteBtn = By.xpath("//input[@value='Delete']");

    public void goToCart() {
    	try {
            System.out.println("Page title before clicking cart: " + driver.getTitle());
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(cartBtn)).click();
            System.out.println("Clicked on Cart.");
        } catch (Exception e) {
            System.out.println("Failed to click cart: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void increaseQuantity() throws InterruptedException {
    	driver.findElement(quantityDropdown).click();
        Thread.sleep(5000);
    }
/*
    public void decreaseToOne() throws InterruptedException {
        driver.findElement(quantityDropdown).sendKeys("1");
        Thread.sleep(5000);
    }

    public void deleteProduct() throws InterruptedException {
        driver.findElement(deleteBtn).click();
        Thread.sleep(5000);
    }
    */
}

