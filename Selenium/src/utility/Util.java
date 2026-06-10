package utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Util {
	public static void takesScreenshot(WebDriver driver, String screenshotname ) throws IOException {
	TakesScreenshot ts=(TakesScreenshot)driver;
    File temp = ts.getScreenshotAs(OutputType.FILE);
    File src=new File("./errorShot/"+screenshotname+".png");
    org.openqa.selenium.io.FileHandler.copy(temp, src);
}
}
