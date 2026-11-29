package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProfilePage extends BaseTest {

    public ProfilePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "userName-value")
    public WebElement profileName;
    @FindBy(id = "submit")
    public List<WebElement> profileButtons;
    @FindBy(id = "gotoStore")
    public WebElement goToBookStoreButton;
    @FindBy(linkText = "Git Pocket Guide")
    public WebElement book1;
    @FindBy(linkText = "Speaking JavaScript")
    public WebElement book2;

    //-----------------------

    public String profileNameText() {
        return profileName.getText();
    }

    public WebElement logOutButton() {
        for (int i = 0; i < profileButtons.size(); i++) {
            if (profileButtons.get(i).getText().equals("Logout")) {
                return profileButtons.get(i);
            }
        }
        return null;
    }

    public void clickOnGoToBookstoreButton() {
        goToBookStoreButton.click();
    }

}
