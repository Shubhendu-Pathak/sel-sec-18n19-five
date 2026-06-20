package sel_sec20_two.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sel_sec20_two.AbstractComponents.AbstractComponents;

public class Landingpage extends AbstractComponents {

	WebDriver driver;

	@FindBy(id="userEmail")
	WebElement ue;

	@FindBy(id="userPassword")
	WebElement up;

	@FindBy(id="login")
	WebElement submit;

	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
public Landingpage(WebDriver driver) {
	super(driver);
	this.driver = driver;
	PageFactory.initElements(driver, this);
}
	

public ProductCatalogue loginApplication(String email, String password) {
	ue.sendKeys(email);
	up.sendKeys(password);
	submit.click();
	ProductCatalogue pd = new ProductCatalogue(driver);
	return pd;
}

public String getErrorMessage() {
	waitForWebElementToAppear(errorMessage);
	return errorMessage.getText();
}

public void gotopage()
{
	driver.get("https://rahulshettyacademy.com/client");
}

}
