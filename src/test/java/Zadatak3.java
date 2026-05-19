import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak3 {
    static void main() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com");

        WebElement searchBox= driver.findElement(By.id("sb_form_q"));
        searchBox.sendKeys("Wikipedia");
        searchBox.sendKeys(Keys.ENTER);

        WebElement wikipedia=driver.findElement(By.linkText("Wikipedia"));
        wikipedia.click();

        ArrayList<String>listTab=new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(listTab.get(1));

        WebElement searchBar=driver.findElement(By.id("searchInput"));
        searchBar.sendKeys("Nikola Tesla");
        //searchBar.sendKeys(Keys.ENTER);
        Thread.sleep(2000);
        WebElement searchBar2= driver.findElement(By.cssSelector(".pure-button.pure-button-primary-progressive"));
        searchBar2.click();





       // driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys("Wikipedia");
        //driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys(Keys.ENTER);
       // Thread.sleep(3000);
        //driver.findElement(By.xpath("/html/body/div[3]/main/ol/li[1]/div[1]/div[2]/div/a/div[1]/div/div/img")).click();


    }
}
