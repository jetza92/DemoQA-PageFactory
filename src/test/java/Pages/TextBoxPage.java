package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TextBoxPage extends BaseTest {

    public TextBoxPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "userName")
    public WebElement fullNameField;

    @FindBy(id = "userEmail")
    public WebElement emailField;

    @FindBy(id = "currentAddress")
    public WebElement currentAddressField;

    @FindBy(id = "permanentAddress")
    public WebElement permanentAddressField;

    @FindBy(id = "submit")
    public WebElement submitButton;

    @FindBy(id = "name")
    public WebElement nameParagraph;

    @FindBy(id = "email")
    public WebElement emailParagraph;

    @FindBy(css = "p#currentAddress.mb-1")
    public WebElement currentAddressParagraph;

    @FindBy(css = "p#permanentAddress.mb-1")
    public WebElement permanentAddressParagraph;

    //------------------------------------

    public void inputFullName(String fullName) {
        fullNameField.clear();
        fullNameField.sendKeys(fullName);
    }
    public void inputEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }
    public void inputCurrentAddress(String currentAddress) {
        currentAddressField.clear();
        currentAddressField.sendKeys(currentAddress);
    }
    public void inputPermanentAddress(String permanentAddress) {
        permanentAddressField.clear();
        permanentAddressField.sendKeys(permanentAddress);
    }
    public void clickOnSubmitButton() {
        submitButton.click();
    }
}
