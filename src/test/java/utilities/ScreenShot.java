package utilities;
 
import java.io.File;
import java.io.IOException;
 
 
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
 
public class ScreenShot {
	public static String captureScreenshot(String testname, WebDriver driver) throws IOException
	{
		String path = System.getProperty("user.dir")+"/Screenshots/"+testname+".png";
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(path);
		FileHandler.copy(src, dest);
		return path;
	}
 
}