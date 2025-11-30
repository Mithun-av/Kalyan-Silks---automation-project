package login_page;


import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class t1 {
WebDriver driver;

	@BeforeClass
	public void m1() {
		driver = new EdgeDriver();
		driver.get("https://kalyansilks.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void m2() throws Exception {
		
		

		    FileInputStream fis = new FileInputStream("D:\\work\\project.xlsx");
		    XSSFWorkbook workbook = new XSSFWorkbook(fis);
		    XSSFSheet sheet = workbook.getSheetAt(0);

		    int rowCount = sheet.getLastRowNum();
		    int colCount = sheet.getRow(0).getLastCellNum();

		    Object[][] data = new Object[rowCount][colCount];

		    for (int i = 1; i <= rowCount; i++) {
		        XSSFRow row = sheet.getRow(i);

		        for (int j = 0; j < colCount; j++) {
		            data[i - 1][j] = row.getCell(j).toString();
		        }
		    }

		    workbook.close();
		    fis.close();
		    return;
		}
	
	By log = By.xpath("//a [@href=\"/login/email-login\"]");
	By email =By.xpath("//input[@name=\"email\"]");
	By password =By.xpath("//input[@name=\"password\"]");
	By loginbtn =By.xpath("//button[@type=\"submit\"]");

		
	
		
	}

