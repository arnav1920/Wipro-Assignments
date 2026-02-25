package maven;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")))
                .sendKeys("mobile phone");
        
        driver.findElement(By.id("nav-search-submit-button")).click();
        
        Thread.sleep(2000);
        
        driver.findElement(By.id("a-autoid-1-announce")).click();
        
        Thread.sleep(2000);
        
        driver.findElement(By.id("nav-cart")).click();
        
        Thread.sleep(2000);
        
        driver.findElement(By.name("proceedToRetailCheckout")).click();

        Thread.sleep(2000);
        
        driver.close();
    }
}
