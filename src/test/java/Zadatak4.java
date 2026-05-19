import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak4 {
    static void main() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();

        driver.navigate().to("https://practicetestautomation.com/");
        WebElement practice= driver.findElement(By.id("menu-item-20"));
        practice.click();

       //WebElement testLoginPage= driver.findElement(By.xpath("/html/body/div/div/section/div/div/article/div[2]/div[1]/div[1]/p/a"));
      //  testLoginPage.click();
       WebElement testLoginPage1= driver.findElement(By.linkText("Test Login Page"));
        testLoginPage1.click();


        WebElement username= driver.findElement(By.id("username"));
        username.sendKeys("student");

        WebElement password= driver.findElement(By.id("password"));
        password.sendKeys("Password123");

        WebElement id= driver.findElement(By.id("submit"));
        id.click();

        String expected="Logged In Successfully";
        WebElement actual= driver.findElement(By.className("post-title"));

        Assert.assertEquals(actual.getText(),expected);

        // jos dodaj asertacije





    }
}
