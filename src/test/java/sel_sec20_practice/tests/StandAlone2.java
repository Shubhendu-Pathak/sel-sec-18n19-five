package sel_sec20_practice.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import sel_sec20_two.PageObjects.Cartpage;
import sel_sec20_two.PageObjects.CheckoutPage;
import sel_sec20_two.PageObjects.Confirmationpage;
import sel_sec20_two.PageObjects.Landingpage;
import sel_sec20_two.PageObjects.ProductCatalogue;

public class StandAlone2 {

	public StandAlone2() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String prodName = "ZARA COAT 3";
	 	System.setProperty("webdriver.chrome.driver",
                "D:\\chrome_downloads\\chromedriver-folder\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        
//        ------------------------------
        
        Landingpage  lp = new Landingpage(driver);
        lp.gotopage();
        ProductCatalogue pc = lp.loginApplication("anshika@gmail.com", "Iamking@000");
        pc.addtocart(prodName);
        
        Cartpage cp = lp.goToCartPage();
		Boolean match = cp.verifycartprod(prodName);
		System.out.println(match);
		
		CheckoutPage ckp = cp.goToCheckout();
		ckp.submitdropdown("india");
		Confirmationpage cfp = ckp.gotoconfpage();
		
	String confirmMessage = cfp.getConfirmationMessage();
	Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
//	driver.close(); 
//	
				
        
        
//        ------------------------
        
//        driver.get("https://rahulshettyacademy.com/client");
//        
//        driver.findElement(By.id("userEmail")).sendKeys("atik@gmail.com");
//		driver.findElement(By.id("userPassword")).sendKeys("Berman_502");
//		driver.findElement(By.id("login")).click();
////		Thread.sleep(3000);
//		
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//     	List<WebElement> prods =  driver.findElements(By.cssSelector(".mb-3"));
//     	System.out.println(prods);
//     	WebElement prod = prods.stream().filter(a -> a.getText().contains(prodName)).findFirst().orElse(null);
//     	System.out.println(prod);
//     	prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
//     	
//    	Thread.sleep(3000);
////		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//		//loading name = ng-animating
////		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
//		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
//     	
//		List<WebElement> cartprods =  driver.findElements(By.cssSelector("h3"));
//		System.out.println(cartprods);
//		Boolean match = cartprods.stream().anyMatch( a  -> a.getText().equalsIgnoreCase(prodName) );
//		System.out.println(match);
//		
//		driver.findElement(By.cssSelector(".totalRow button")).click();
//		driver.findElement(By.xpath("//*[@class='input txt']")).sendKeys("123");
//		driver.findElement(By.xpath("(//*[@class='input txt']) [2]")).sendKeys("Mylove Bravo Khochikar");
//		driver.findElement(By.xpath("//*[@name='coupon']")).sendKeys("rahulshettyacademy");
//		driver.findElement(By.xpath("//button[text()='Apply Coupon']")).click();
//		Thread.sleep(4000);
//		
//		Actions a= new Actions(driver);
//		a.sendKeys(driver.findElement(By.xpath("//*[@placeholder='Select Country']")), "india").build().perform();
////		Thread.sleep(4000);
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results ")));
//		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
//		// regex xpath (//button[contains(@class,'ta-item')])[2]
//		driver.findElement(By.cssSelector(".action__submit")).click();
//		Thread.sleep(4000);
//		
//		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
//		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
////		driver.close(); 
		
		
     	
	}

}
