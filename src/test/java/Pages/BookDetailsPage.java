package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookDetailsPage extends BaseTest {

    public BookDetailsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[text()='Add To Your Collection']")
    public WebElement addToCollectionButton;

    @FindBy(xpath = "//button[text()='Back To Book Store']")
    public WebElement backToBookStoreButton;

    //--------------

    public void clickOnaddToCollectionButton() {
        addToCollectionButton.click();
    }
    public void clickOnBackToBookstoreButton() {
        backToBookStoreButton.click();
    }
}

