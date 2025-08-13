package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class AdminPageObjects1 {

    @FindBy(how = How.XPATH, using = "//span[text()='Admin']")
    public static WebElement adminTab;

    @FindBy(how = How.XPATH, using = "//span[text()='Job ']")
    public static WebElement jobDropdown;

    @FindBy(how = How.XPATH, using = "//a[text()='Job Titles']")
    public static WebElement jobTitlesOption;

    @FindBy(how = How.XPATH, using = "(//div[@class='oxd-table-card'])[1]")
    public static WebElement firstJobTitleCard;

}