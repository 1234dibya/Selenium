package demo;

import org.openqa.selenium.edge.EdgeDriver;

public class ToCaptureTitle_amazon {

	public static void main(String[] args) {
		EdgeDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		String titleOfWebpage = driver.getTitle();
		System.out.println(titleOfWebpage);
	}

}
