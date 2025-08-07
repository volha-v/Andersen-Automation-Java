package HW18;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.DriverManager;

public class RegistrationPage {
    private WebDriver driver;
    private DriverManager DriverSetUp;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebDriver getDriver() {
        return driver;
    }

    By firstNameLocator = By.name("firstName");
    By lastNameLocator = By.name("lastName");
    By dateOfBirthLocator = By.name("dateOfBirth");
    By emailLocator = By.name("email");
    By passwordLocator = By.name("password");
    By passwordConfirmationLocator = By.name("passwordConfirmation");

    By submitButton = By.xpath("(//button[@type=\"submit\"])");

    public void openRegistrationPage() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qa-course-01.andersenlab.com/registration");
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameLocator).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameLocator).sendKeys(lastName);
    }

    public void enterDateOfBirth(String dateOfBirth) {
        driver.findElement(dateOfBirthLocator).sendKeys(dateOfBirth);
        driver.findElement(dateOfBirthLocator).sendKeys(Keys.ENTER);
    }

    public void enterEmail(String email) {
        driver.findElement(emailLocator).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordLocator).sendKeys(password);
    }

    public void enterPasswordConfirmation(String passwordConfirmation) {
        driver.findElement(passwordConfirmationLocator).sendKeys(passwordConfirmation);
    }

    public void clickSubmitButton() {
        WebElement button = driver.findElement(submitButton);
        button.click();
    }
}
