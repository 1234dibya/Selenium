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

public class Demo_webshopExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./testData/D.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String URL = wb.getSheet("Sheet1").getRow(0).getCell(0).toString();
		String FN = wb.getSheet("Sheet1").getRow(1).getCell(0).toString();
	//	String LN = wb.getSheet("Sheet1").getRow(2).getCell(0).getStringCellValue();
		String EMAIL = wb.getSheet("Sheet1").getRow(3).getCell(0).toString();
		String PASS = wb.getSheet("Sheet1").getRow(4).getCell(0).toString();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.name("firstname")).sendKeys(FN);
		//driver.findElement(By.name("lastname")).sendKeys(LN);
		driver.findElement(By.name("reg_email__")).sendKeys(EMAIL);
		driver.findElement(By.name("reg_passwd__")).sendKeys(PASS);

	}

}
