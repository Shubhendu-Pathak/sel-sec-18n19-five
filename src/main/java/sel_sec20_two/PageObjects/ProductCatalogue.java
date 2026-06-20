package sel_sec20_two.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sel_sec20_two.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {

	
	WebDriver driver;
	
	@FindBy(css = ".mb-3" )
	List<WebElement> products;

	@FindBy(css = ".ng-animating")
	WebElement spinner;


	By productsBy = By.cssSelector(".mb-3");
	By addtocart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
		
		
		public ProductCatalogue(WebDriver driver) {
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		
		public void addtocart(String prodName) throws InterruptedException {
		waitForElementToAppear(productsBy);
	 	WebElement prod = products.stream().filter( a -> a.findElement(By.cssSelector("b")).getText().equals(prodName)).findFirst().orElse(null);
		System.out.println(prod);
		prod.findElement(addtocart).click();
		Thread.sleep(4000);
//		waitForElementToAppear(toastMessage);
//		waitForElementToDisAppear(spinner);
		System.out.println("Added to cart ends successfully");
		}

		
		

}
