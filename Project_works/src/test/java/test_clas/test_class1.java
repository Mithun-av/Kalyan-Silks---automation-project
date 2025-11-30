package test_clas;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import login_page.Login;

public class test_class1 {
	WebDriver driver;
	
	@BeforeClass
	public void m1() throws Exception {
		driver = new EdgeDriver();
		driver.get("https://kalyansilks.com/");
		driver.manage().window().maximize();
		Thread.sleep(1500);
		
		Login ob = new Login(driver);
		ob.titlecheck();
		
	}
	
	@Test
	public void m2() throws Exception {
		Login ob =new Login(driver);
		ob.setvalues("mithun555777@gmail.com", "Mithun123@");
		ob.login();
		ob.search();
		ob.m4();
		
	}
	
	@AfterClass
	public void teardown() {
		
		System.out.println("successfull");
	}
	
	

}
