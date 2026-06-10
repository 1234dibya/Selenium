package demo;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureSessionId {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.abhibus.com/");
		String parentId = driver.getWindowHandle();//to capture session Id or window Id
		System.out.println(parentId);

	}

}
