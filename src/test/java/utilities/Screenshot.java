package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
	 public static int i=1;
		public static void takeScreenshot(WebDriver driver) throws IOException {
			System.out.println("Taking Screenshot");
			File scrFile;
			scrFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(scrFile,new File("C:\\Users\\Administrator\\Desktop\\module_2\\module2\\screenshots\\step" + i +".jpeg"));
			i++;
	}

}
