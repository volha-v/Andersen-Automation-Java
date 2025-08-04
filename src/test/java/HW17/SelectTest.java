package HW17;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import urls.Links;
import utils.DriverSetUp;

public class SelectTest {

    @Test
    public void verificationMessage() throws InterruptedException {

        WebDriver driver = DriverSetUp.getDriver();
        driver.get(Links.SIGN_IN_PAGE.getLink());
        driver.findElement(By.name("email")).sendKeys("Ivan1@a.com");
        driver.findElement(By.name("password")).sendKeys("1a01012000");
        WebElement button = driver.findElement(By.xpath("(//button[@type=\"submit\"])"));
        button.click();

        Thread.sleep(1000);
        WebElement buttonAQAPractice = driver.
                findElement(By.xpath("//div[contains(@class, 'bg-yellow-400') and .//div[text()='AQA Practice']]\n"));
        Actions actions = new Actions(driver);

        actions.moveToElement(buttonAQAPractice).click().build().perform();
        Thread.sleep(1000);
        actions.moveToElement(driver.findElement(By.xpath("//div[text()='Select']"))).click().build().perform();
        Thread.sleep(1000);

        WebElement country = driver.findElement(By.xpath("//select[@title='Select country']"));
        Select selectContry = new Select(country);
        selectContry.selectByContainsVisibleText("USA");
        Thread.sleep(1000);

        WebElement language = driver.findElement(By.xpath("//select[@title='Select language']"));
        Select selectLanguage = new Select(language);
        selectLanguage.selectByContainsVisibleText("English");
        Thread.sleep(1000);

        WebElement type = driver.findElement(By.xpath("//select[@title='Select type']"));
        Select selectType = new Select(type);
        selectType.selectByContainsVisibleText("Testing");
    }
}