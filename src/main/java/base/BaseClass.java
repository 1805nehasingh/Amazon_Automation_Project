package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BaseClass {
    public static WebDriver driver;

    public static void launchBrowser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

       // clickContinueShoppingButton(); // 👈 Call method here
    }

    public static void closeBrowser() {
        driver.quit();
    }

    // 👇 Click "Continue Shopping" button if visible
   /* public static void clickContinueShoppingButton() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            By continueShoppingButton = By.xpath("//button[@class='a-button-text' and text()='Continue shopping']");

            wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
            driver.findElement(continueShoppingButton).click();
            System.out.println("Clicked on 'Continue Shopping' button.");
        } catch (Exception e) {
            System.out.println("'Continue Shopping' button not found. Continuing normally.");
        }
    } 
    */
}
