import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak2 {
    static void main() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();

        JavascriptExecutor js=(JavascriptExecutor) driver;

        driver.navigate().to("https://www.google.com");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        ArrayList<String>listaTabova=new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(listaTabova.get(1));
        driver.navigate().to("https://www.pinterest.com/");
        driver.switchTo().window(listaTabova.get(2));
        driver.navigate().to("https://n1info.rs/");
        driver.switchTo().window(listaTabova.get(3));
        driver.navigate().to("https://www.instagram.com/");
        driver.switchTo().window(listaTabova.get(4));
        driver.navigate().to("https://www.pcloud.com/");
        driver.switchTo().window(listaTabova.get(5));
        driver.navigate().to("https://www.24kitchen.rs/");
/*
        driver.switchTo().window(listaTabova.get(1));
        driver.close();
        driver.switchTo().window(listaTabova.get(2));
        driver.close();
        driver.switchTo().window(listaTabova.get(3));
        driver.close();
        driver.switchTo().window(listaTabova.get(4));
        driver.close();
        driver.switchTo().window(listaTabova.get(5));
        driver.close()

        for(int i=0;i< listaTabova.size();i++){
            driver.switchTo().window(listaTabova.get(i));
            driver.close();
        }
*/        for(int i=0;i< listaTabova.size();i++){
            driver.switchTo().window(listaTabova.get(i));
          //  System.out.println(driver.getCurrentUrl());  //stampam u konzoli link da bih ga tacno uhvatio
            if(!driver.getCurrentUrl().equals("https://www.google.com/")){  //mora da se doda slash /
                driver.close();
            }
        }

    }
}
