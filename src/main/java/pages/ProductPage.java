package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

  // By product = By.xpath("//a[@class='a-link-normal s-line-clamp-2 s-line-clamp-3-for-col-12 s-link-style a-text-normal']");
    
    By addToCart = By.xpath("//button[@name='submit.addToCart']");
   
    

    public void addProductToCart() throws InterruptedException {
       //driver.findElement(product).click();
        //Thread.sleep(2000);
        
        

        driver.findElement(addToCart).click();
       
        Thread.sleep(3000);
    }
}
