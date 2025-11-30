package login_page;
import java.io.File;
import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class Login {
	WebDriver driver;
	
	By log = By.xpath("//a [@href=\"/login/email-login\"]");
	By email =By.xpath("//input[@name=\"email\"]");
	By password =By.xpath("//input[@name=\"password\"]");
	By loginbtn =By.xpath("//button[@type=\"submit\"]");
	
	
	By search = By.cssSelector("svg.res_header_icons");
	By searchkeys = By.xpath("//input[@placeholder=\"What are you looking for?\"]");
	By product = By.xpath("//img[@class=\"main_product_img\"]");
		
	By scroll = By.xpath("//button[@class=\"inline-flex items-center justify-center whitespace-nowrap text-sm font-medium ring-offset-background transition-colors disabled:cursor-not-allowed bg-primary text-primary-foreground hover:bg-primary/90 pdp_cart preorder0\"]");
	
	By cart = By.xpath("//a[@href=\"/shopping-cart\"]");

	
	By checkout = By.xpath("//a[@href=\"/checkout\"]");
	
		


	
	public Login (WebDriver driver) {
		this.driver = driver;

	}
	
	public void setvalues(String email, String password) throws Exception {
		
		driver.findElement(log).click();
		Thread.sleep(2000);
		
		driver.findElement(this.email).sendKeys(email);
		driver.findElement(this.password).sendKeys(password);
		
		Thread.sleep(2000);
	}
	
	public void login() {
		driver.findElement(loginbtn).click();
		
	}
	
	
	public void search() throws Exception {
		//adding a product to cart
		
		Thread.sleep(2000);

	    WebElement search1 = driver.findElement(search);
	    search1.click();	    
	   
	    WebElement enterkeys= driver.findElement(searchkeys);
	    enterkeys.sendKeys("Red dress",Keys.ENTER);
	  
	    Thread.sleep(2000);
	  
		driver.findElement(product).click();
		
		Thread.sleep(2000);
		
		WebElement a = driver.findElement(scroll);
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", a);
		a.click();
		
		Thread.sleep(2000);
		
		driver.findElement(cart).click();
		
		Thread.sleep(2000);
		
		driver.findElement(checkout).click();
		
		
	}
	
	public void m4()throws IOException, Exception {
		//screenshot 
		
		Thread.sleep(2000); 
		

		File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		FileHandler.copy(screenshot, new File("D:\\work\\screenshot.png"));
		

	}
	
	
	public void titlecheck() {
		
		String expectedtitle= "Kalyan Silks | Buy Online Sarees, Bridal Sarees & Kanchipuram Silks";
		String actualtitle=driver.getTitle();
		if(expectedtitle.equals(actualtitle)) {
			
			System.out.println("Title matched");
			
		}else {
			
			System.out.println("Title not matched");

		}
		
		
	}
     

}
