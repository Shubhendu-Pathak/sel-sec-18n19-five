package sel_sec20_two.PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sel_sec20_two.AbstractComponents.AbstractComponents;


public class Cartpage extends AbstractComponents {

	WebDriver driver;
	
	@FindBy(css = ".totalRow button")
	WebElement checkoutEle;

	@FindBy(css = ".cartSection h3")
	private List<WebElement> cartprods;
	
	
	public Cartpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public Boolean verifycartprod(String prodName) {
		Boolean match = cartprods.stream().anyMatch( a  -> a.getText().equalsIgnoreCase(prodName) );
		System.out.println(match);
		return match;
	}
	
	public CheckoutPage goToCheckout() {
		checkoutEle.click();
		return new CheckoutPage(driver);
	}

}