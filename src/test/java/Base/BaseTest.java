package Base;

import Pages.*;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;


public class BaseTest {
    //https://demoqa.com/text-box
    //Koristeci Page Factory pristup popuniti formu,
    // kliknuti na dugme submit i proveriti da li se podaci iz forme pravilno prikazuju.

    public static WebDriver driver;
    public WebDriverWait wait;
    public HomePage homePage;
    public SidebarPage sidebarPage;
    public LoginPage loginPage;
    public ProfilePage profilePage;
    public TextBoxPage textBoxPage;
    public WebTablesPage webTablesPage;
    public BookStorePage bookStorePage;
    public BookDetailsPage bookDetailsPage;
    public ExcelReader excelReader;

    @BeforeClass
    public void setUp() {

    }

    // Ako imamo neki code ili deo koji se ponavlja kroz razne klase u projektu
    // taj deo mozemo da izdvojimo u posebnu metodu u BaseTest
    // i da je pozivamo gde ima potrebe
    public void logIn() {
        loginPage.inputUsername(excelReader.getStringData("Sheet1", 1,0));
        loginPage.inputPassword(excelReader.getStringData("Sheet1", 1,1));
        loginPage.clickOnLoginButton();
    }

    public void scrollToElement(WebElement element) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(1000);

    }
}
