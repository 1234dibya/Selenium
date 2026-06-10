package dataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./testData/Demowebshopregistration.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String URL = wb.getSheet("Sheet2").getRow(0).getCell(0).toString();
		String FN = wb.getSheet("Sheet2").getRow(1).getCell(0).toString();
		String LN = wb.getSheet("Sheet2").getRow(1).getCell(1).toString();
		String EMAIL = wb.getSheet("Sheet2").getRow(2).getCell(0).toString();
		String PASSWORD = wb.getSheet("Sheet2").getRow(3).getCell(0).toString();
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.name("firstname")).sendKeys(FN);
		driver.findElement(By.name("lastname")).sendKeys(LN);
		WebElement day = driver.findElement(By.id("day"));
		WebElement month = driver.findElement(By.id("month"));
		WebElement year = driver.findElement(By.id("year"));
		Select a=new Select(day);
		Select b=new Select(month);
		Select c=new Select(year);
		a.selectByIndex(1);
		b.selectByValue("2");
		c.selectByVisibleText("2025");
		driver.findElement(By.name("reg_email__")).sendKeys(EMAIL);
		driver.findElement(By.name("reg_passwd__")).sendKeys(PASSWORD);
	}

}
