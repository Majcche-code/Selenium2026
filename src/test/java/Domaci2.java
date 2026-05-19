import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Domaci2 {
    static void main() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");

        //logovanje validnim kredencijalima

        WebElement usernameField= driver.findElement(By.id("user-name"));
        usernameField.sendKeys("standard_user");
        WebElement passwordField= driver.findElement(By.id("password"));
        passwordField.sendKeys("secret_sauce");
        WebElement loginButton= driver.findElement(By.id("login-button"));
        loginButton.click();

        Thread.sleep(3000);

        String expectedUrl="https://www.saucedemo.com/inventory.html";
        String actualUrl= driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);

        WebElement burgerMenu= driver.findElement(By.id("react-burger-menu-btn"));
        Assert.assertTrue(burgerMenu.isDisplayed());

        burgerMenu.click();
        



    }
}
/*
2. Na sajtu https://www.saucedemo.com/ otvoriti login stranicu i izvrsiti logovanje koristeci:
1) validne kredencijale
2) nevalidne kredencijale
- Koristiti asertacije
 */
