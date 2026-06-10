package dataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebshopExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./testData/Demowebshopregistration.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		// Call methods
		String URL = wb.getSheet("Sheet1").getRow(0).getCell(0).toString();
		String FN = wb.getSheet("Sheet1").getRow(1).getCell(0).toString();
		String LN = wb.getSheet("Sheet1").getRow(2).getCell(0).getStringCellValue();
		String EMAIL = wb.getSheet("Sheet1").getRow(3).getCell(0).toString();
		String PWD = wb.getSheet("Sheet1").getRow(4).getCell(0).toString();
		String CFPWD = wb.getSheet("Sheet1").getRow(5).getCell(0).toString();
		
		// Script
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get(URL);
		
		driver.findElement(By.id("gender-male")).click();
		
		driver.findElement(By.id("FirstName")).sendKeys(FN);
		
		driver.findElement(By.id("LastName")).sendKeys(LN);
		
		driver.findElement(By.id("Email")).sendKeys(EMAIL);
		
		driver.findElement(By.id("Password")).sendKeys(PWD);
		
		driver.findElement(By.id("ConfirmPassword")).sendKeys(CFPWD);
		
		driver.findElement(By.id("register-button")).click();
		driver.quit();
		
	}



}

