import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium1 {
   public static void main(String []args){
       WebDriverManager.chromedriver().setup(); // postavljam driver

       WebDriver driver=new ChromeDriver(); //kreiramo objekat sa kojim cemo da radimo

      // driver.get("https://www.google.com");

       driver.navigate().to("https://www.google.com");
       driver.manage().window().maximize();
       System.out.println(driver.getCurrentUrl());
       driver.navigate().to("https://www.youtube.com");
       System.out.println(driver.getCurrentUrl());
       driver.navigate().refresh();
       driver.quit();
      // driver.close();  // moze i ovako



   }
}
