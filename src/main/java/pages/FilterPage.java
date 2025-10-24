package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FilterPage {
    WebDriver driver;

    public FilterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void applyFilters() throws InterruptedException {
      //  driver.findElement(By.xpath("//span[text()='Intel Core i5']")).click();
       // Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='Dell']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[text()='8 GB']")).click();
        Thread.sleep(5000);
        
   
       // driver.findElement(By.xpath("//span[@class='a-size-base a-color-base' and text()='15\" - 16\"']")).click();
        //Thread.sleep(5000);
        driver.findElement(By.xpath("//span[@class='a-size-base a-color-base' and text()='SSD']")).click();
        Thread.sleep(5000);
    }
}
