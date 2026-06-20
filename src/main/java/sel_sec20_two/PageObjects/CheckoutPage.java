package sel_sec20_two.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sel_sec20_two.AbstractComponents.AbstractComponents;

public class CheckoutPage  extends AbstractComponents {

	WebDriver driver;
	
	@FindBy(css=".ta-results")
	List<WebElement> countries;
	
	@FindBy(css=".action__submit")
	WebElement submit;
	
	By selectCountry = By.xpath("//*[@placeholder='Select Country']");
	By results = By.cssSelector(".ta-results ");
	
	public CheckoutPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void submitdropdown(String nation) throws InterruptedException {

		driver.findElement(By.xpath("//*[@class='input txt']")).sendKeys("123");
		driver.findElement(By.xpath("(//*[@class='input txt']) [2]")).sendKeys("Mylove Bravo Khochikar");
		driver.findElement(By.xpath("//*[@name='coupon']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//button[text()='Apply Coupon']")).click();
		Thread.sleep(4000);
		
		Actions a= new Actions(driver);
		a.sendKeys(driver.findElement(selectCountry), nation).build().perform();
//		Thread.sleep(4000);
		waitForElementToAppear(results);
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
		// regex xpath (//button[contains(@class,'ta-item')])[2]
		
	}
	
	public Confirmationpage gotoconfpage() {
		submit.click();
		return new Confirmationpage(driver);
	}

}
