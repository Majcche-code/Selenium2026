import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class Selenium10 {

    WebDriver driver;    //jedan objekat drivera
    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");
    }

    @BeforeMethod
    public  void pageSetUp(){
        WebElement practiceButton=driver.findElement(By.id("menu-item-20"));
        practiceButton.click();
        WebElement testLogInPageButton= driver.findElement(By.linkText("Test Login Page"));
        testLogInPageButton.click();
    }

    @Test(priority = 1)
    public void userCanLogIn(){
        WebElement usernameField= driver.findElement(By.id("username"));
        WebElement passwordField= driver.findElement(By.id("password"));
        WebElement submitButton= driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        WebElement logOutButton= driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logOutButton.isDisplayed());
        WebElement loggedINMassage= driver.findElement(By.className("has-text-align-center"));
        Assert.assertTrue(loggedINMassage.isDisplayed());
    }
    @Test(priority = 2)
    public void userCanLogOut(){
        WebElement usernameField= driver.findElement(By.id("username"));
        WebElement passwordField= driver.findElement(By.id("password"));
        WebElement submitButton= driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        WebElement logOutButton= driver.findElement(By.linkText("Log out"));
        logOutButton.click();

        WebElement loginForm=driver.findElement(By.id("login"));
        Assert.assertTrue(loginForm.isDisplayed());
    }
    //neispravni username
    @Test(priority = 3)
    public void userWithInvalidUsername(){
        WebElement usernameField= driver.findElement(By.id("username"));
        WebElement passwordField= driver.findElement(By.id("password"));
        WebElement submitButton= driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("sstudent");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        WebElement errorMassage= driver.findElement(By.id("error"));
        Assert.assertTrue(errorMassage.isDisplayed());

        WebElement loginForm= driver.findElement(By.id("main-container"));
        Assert.assertTrue(loginForm.getText().contains("username is invalid"));
    }
    //neispravni password
    @Test(priority = 4)
    public void userWithInvalidPassword(){
        WebElement usernameField= driver.findElement(By.id("username"));
        WebElement passwordField= driver.findElement(By.id("password"));
        WebElement submitButton= driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("Ppassword123");
        submitButton.click();

        WebElement errorMassage= driver.findElement(By.id("error"));
        Assert.assertTrue(errorMassage.isDisplayed());

        WebElement loginForm= driver.findElement(By.id("main-container"));
        Assert.assertTrue(loginForm.getText().contains("password is invalid"));

    }

    @AfterMethod
    public void clearCookies(){
      //  driver.manage().deleteAllCookies();
    }
    @AfterClass
    public void tearDown(){
       // driver.quit();
    }
}
