package TestPkg;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.Test;

import BasePkg.BaseClass;
import PagePkg.Registration_Page;

public class Registration_Test extends BaseClass {
	
	@Test
	public void registrationtest() throws IOException
	{
	   
		Registration_Page obj = new Registration_Page(driver);

	    String actualtitle = obj.titlemthd();
	    Assert.assertEquals(actualtitle, "demosite");

	    obj.setvalues();
	    obj.genderselection();
	    obj.dateofbirthmthd();
	    obj.subjectselection("Maths");
	    obj.hobbyselection();

	    obj.imageupload("C:\\Users\\share\\OneDrive\\Pictures\\image_2.jpg");

	    obj.addressmthd();
	    obj.statemthd();
	    obj.citymthd();

	    // Capture Screenshot
	    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    File destination =new File("Screenshot/RegistrationForm.png");

	    FileUtils.copyFile(src, destination);

	    obj.submitmthd();
	}
}
