package maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class YahooLogin {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://login.yahoo.com/");
        Thread.sleep(3000);

        driver.findElement(By.id("login-username")).sendKeys("mr.arnav19@yahoo.com");

        driver.findElement(By.id("login-signin")).click();
        Thread.sleep(3000);

        driver.findElement(By.id("login-passwd")).sendKeys("@");

        driver.findElement(By.id("login-signin")).click();
        Thread.sleep(5000);
        
        driver.findElement(By.id("ybarMailIndicator")).click();
        Thread.sleep(30000);

        driver.quit();
    }
}
