package assignment;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_olive {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.olivegarden.com/home");
		driver.manage().window().maximize();
		Dimension sizeOfBrowser = driver.manage().window().getSize();
		System.out.println(sizeOfBrowser);
		sizeOfBrowser.getHeight();
		sizeOfBrowser.getWidth();
		
		driver.manage().window().setSize(new Dimension(500,500));
		driver.close();

	}

}
