import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak5 {
    static void main() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        String validUsername="marija.jovanovic988@gmail.com";

        driver.navigate().to("https://wordpress.com/log-in?redirect_to=%2Fsites");
       // Thread.sleep(3000);
        WebElement emailField= driver.findElement(By.id("usernameOrEmail"));
        // dodaj clear
        emailField.sendKeys(validUsername);

        //Thread.sleep(3000);

       //WebElement continueButton= driver.findElement(By.cssSelector(".components-button.is-next-40px-default-size.is-primary"));
        WebElement continueButton= driver.findElement(By.cssSelector("button[type='submit']"));
        continueButton.click();

       // Thread.sleep(3000);

        WebElement passwordField=driver.findElement(By.id("password"));
        passwordField.sendKeys("marijawordpress");

        //ovde sam mogla opet samo da pozovem continueButton

        WebElement logInButton= driver.findElement(By.cssSelector(".components-button.is-next-40px-default-size.is-primary"));
        logInButton.click();

        //provera da li sam na svom nalogu

        WebElement profile= driver.findElement(By.className("masterbar__item-howdy-howdy"));
         String expectedResult="Howdy, marija.jovanovic988";

         Assert.assertTrue(profile.isDisplayed());

        Assert.assertEquals(profile.getText(),expectedResult);
       // Assert.assertEquals(profile.getText().contains(validUsername));


       // WebElement logOutButton= driver.findElement(By.cssSelector(".button.is-link"));
       // logInButton.click();


    }
}
