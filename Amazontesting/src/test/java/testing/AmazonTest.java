package testing;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonTest {

    @Test
    public void amazonAutomation() throws InterruptedException {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Launch Browser
        WebDriver driver = new ChromeDriver();

        // Maximize Browser
        driver.manage().window().maximize();

        // Open Amazon
        driver.get("https://www.amazon.in/");

        Thread.sleep(3000);

        // Search Laptop
        driver.findElement(By.id("twotabsearchtextbox"))
              .sendKeys("Laptop");

        // Click Search Button
        driver.findElement(By.id("nav-search-submit-button"))
              .click();
        
 

        // Open First Product
        driver.findElement(By.cssSelector("#anonCarousel3 > ol > li:nth-child(1) > div > div > div._c2Itd_imageWrapper_1Mnv7"))
              .click();
        
        driver.findElement(By.cssSelector("#nav-logo-sprites")).click();
        
        driver.quit();
    }
}