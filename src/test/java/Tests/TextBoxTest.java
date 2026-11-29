package Tests;

import Base.BaseTest;
import Pages.TextBoxPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TextBoxTest extends BaseTest {

    String fullName, email, currentAddress, permanentAddress;
    WebDriverWait wait;

    @BeforeMethod
    public void pageSetUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demoqa.com/text-box");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        textBoxPage = new TextBoxPage();

        fullName = "Jane Doe";
        email = "janedoe@gmail.com";
        currentAddress = "Camden street";
        permanentAddress = "Greenland road";
    }

    @Test(priority = 1)
    public void userCanSubmitTextBoxFormAndSeeSubmittedData() throws InterruptedException {
        textBoxPage.inputFullName(fullName);
        textBoxPage.inputEmail(email);
        textBoxPage.inputCurrentAddress(currentAddress);
        textBoxPage.inputPermanentAddress(permanentAddress);

        scrollToElement(textBoxPage.submitButton);
        wait.until(ExpectedConditions.elementToBeClickable(textBoxPage.submitButton));
        textBoxPage.clickOnSubmitButton();

        Assert.assertTrue(textBoxPage.nameParagraph.getText().contains(fullName));
        Assert.assertTrue(textBoxPage.emailParagraph.getText().contains(email));
        Assert.assertTrue(textBoxPage.currentAddressParagraph.getText().contains(currentAddress));
        Assert.assertTrue(textBoxPage.permanentAddressParagraph.getText().contains(permanentAddress));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
