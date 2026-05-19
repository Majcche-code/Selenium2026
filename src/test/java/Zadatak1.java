import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak1 {
    static void main() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();

        driver.navigate().to("https://www.linkedin.com/feed/");
        driver.navigate().refresh();
        driver.navigate().to("https://www.joberty.com/sr/");
        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());
        driver.quit();
    }
}
