import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class FivePages {

    public static void main(String[] args) throws InterruptedException {

        String[] urls = {"http://www.automationpractice.pl/index.php",
                "https://zoo.waw.pl/",
                "https://www.w3schools.com/",
                "https://www.clickspeedtester.com/click-counter/",
                "https://andersenlab.com/"
        };

        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(urls[0]);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (int i = 1; i < urls.length; i++) {
            js.executeScript("window.open('" + urls[i] + "', '_blank');");
            Thread.sleep(1000);
        }
    }
}



