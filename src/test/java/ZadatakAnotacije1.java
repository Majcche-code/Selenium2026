import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ZadatakAnotacije1 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");
    }

    @Test(priority = 1)
    public void userCanLogIn(){
        WebElement usernameField= driver.findElement(By.id("user-name"));
        usernameField.clear();
        usernameField.sendKeys("standard_user");
        WebElement passwordField=driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        WebElement logInButton= driver.findElement(By.id("login-button"));
        logInButton.click();

        String expectedUrl="https://www.saucedemo.com/inventory.html";
        String actualUrl= driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
    }
    @Test(priority = 2)
    public void userCanLogOut() throws InterruptedException {

        WebElement usernameField= driver.findElement(By.id("user-name"));
        usernameField.clear();
        usernameField.sendKeys("standard_user");
        WebElement passwordField=driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        WebElement logInButton= driver.findElement(By.id("login-button"));
        logInButton.click();

       // Thread.sleep(3000);

        WebElement hamburgerMenu= driver.findElement(By.id("react-burger-menu-btn"));
        hamburgerMenu.click();
        Thread.sleep(3000);

        WebElement logOutOption= driver.findElement(By.id("logout_sidebar_link"));
        logOutOption.click();
        WebElement logInButton1= driver.findElement(By.id("login-button"));
        Assert.assertTrue(logInButton1.isDisplayed());
    }
    @Test(priority = 3)
    public void lockedUser(){
        WebElement usernameField= driver.findElement(By.id("user-name"));
        usernameField.clear();
        usernameField.sendKeys("locked_out_user");
        WebElement passwordField=driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        WebElement logInButton= driver.findElement(By.id("login-button"));
        logInButton.click();

        WebElement logInForm= driver.findElement(By.className("login-box"));
        Assert.assertTrue(logInForm.getText().contains("Sorry, this user has been locked out"));
    }
    @AfterMethod
            public void tearDown(){
        driver.quit();
    }

}
