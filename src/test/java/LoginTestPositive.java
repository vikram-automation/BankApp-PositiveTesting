import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginTestPositive {
    public static void main(String[]args){
        System.setProperty("webdriver.chrome.driver","C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaebank.ccbp.tech/ebank/login");
        WebElement useridel = driver.findElement(By.id("userIdInput"));
        useridel.sendKeys("142420");
        System.out.println("username entered");
        WebElement passwordel = driver.findElement(By.id("pinInput"));
        passwordel.sendKeys("231225");
        System.out.println("password entered");
        WebElement loginel = driver.findElement(By.className("login-button"));
        loginel.submit();
        System.out.println("Submitted login details");
        String expectedurl1 = "https://qaebank.ccbp.tech/";
        WebDriverWait wait1 =  new WebDriverWait(driver, Duration.ofSeconds(10));
        wait1.until(ExpectedConditions.urlToBe(expectedurl1));
        String currenturl1 = driver.getCurrentUrl();
        if(expectedurl1.equals(currenturl1)){
            System.out.println("Logged in successfully");
            System.out.println(driver.getTitle());
        }
        WebElement logoutel = driver.findElement(By.className("logout-button"));
        logoutel.click();
        String expectedurl2 = "https://qaebank.ccbp.tech/ebank/login";
        WebDriverWait wait2 =  new WebDriverWait(driver, Duration.ofSeconds(10));
        wait2.until(ExpectedConditions.urlToBe(expectedurl2));
        String currenturl2 = driver.getCurrentUrl();
        if(expectedurl2.equals(currenturl2)){
            System.out.println("Logged out successfully");
        }



    }
}
