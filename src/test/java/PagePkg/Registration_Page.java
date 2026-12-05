package PagePkg;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
public class Registration_Page {
	
	WebDriver driver;
		//First Name
		@FindBy(id = "firstName")WebElement firstname;

	    // Last Name
	    @FindBy(id = "lastName") WebElement lastname;

	    // Email
	    @FindBy(id = "userEmail")WebElement email;

	    // Gender
	    @FindBy(xpath = "//*[@id=\"gender-radio-2\"]") WebElement female;
	    
	    // Mobile Number
	    @FindBy(id = "userNumber")WebElement mobile;

	    // Date of Birth
	    @FindBy(id = "dateOfBirthInput") WebElement dateofbirth;

	    // Month drop down
	    @FindBy(className = "react-datepicker__month-select")WebElement month;

	    // Year drop down
	    @FindBy(className = "react-datepicker__year-select")WebElement year;

	    // Day: 15
	    @FindBy(xpath = "//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div/div/div[2]/div[2]/div[3]/div[3]") WebElement day;

	    // Subjects
	    @FindBy(id = "subjectsInput")WebElement subject;

	    // Hobby: Reading
	    @FindBy(xpath = "//*[@id=\"hobbies-checkbox-2\"]")WebElement reading;

	    // Picture upload
	    @FindBy(id = "uploadPicture")WebElement uploadpicture;

	    // Current Address
	    @FindBy(id = "currentAddress")WebElement address;

	    // State drop down
	    @FindBy(id = "state") WebElement state;

	    // State input
	    @FindBy(xpath = "//*[@id=\"react-select-3-input\"]") WebElement stateinput;

	    // City drop down
	    @FindBy(id = "city")WebElement city;

	    // City input
	    @FindBy(xpath = "//*[@id=\"react-select-4-input\"]") WebElement cityinput;

	    // Submit button
	    @FindBy(id = "submit")WebElement submit;

	
	public Registration_Page(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setvalues ()
	{
	    firstname.sendKeys("Sharen");
	    lastname.sendKeys("Merlin");
	    email.sendKeys("sharen@gmail.com");
	    mobile.sendKeys("9876543210");
	}
	
	public void genderselection()
    {
        female.click();
    }
	
	public void dateofbirthmthd()
	{
	    dateofbirth.click();

	    Select m = new Select(month);
	    m.selectByVisibleText("May");

	    Select y = new Select(year);
	    y.selectByVisibleText("1995");

	    day.click();
	}

	public void subjectselection(String subjectname)
	{
	    subject.sendKeys(subjectname);
	    subject.sendKeys(Keys.ENTER);
	}
	
	public void hobbyselection()
	{
	    reading.click();
	}
	
	public void imageupload(String filepath)
	{
	    uploadpicture.sendKeys(filepath);
	}
	
	
	public void addressmthd()
    {
        address.sendKeys("123 fake Street");
    }
	
	public void statemthd()
	{
	    Actions act = new Actions(driver);
	    act.moveToElement(state).click().perform();

	    stateinput.sendKeys("NCR");
	    stateinput.sendKeys(Keys.ENTER);
	}

	public void citymthd()
	{
	    Actions act = new Actions(driver);
	    act.moveToElement(city).click().perform();

	    cityinput.sendKeys("Delhi");
	    cityinput.sendKeys(Keys.ENTER);
	}

	
	public void submitmthd()
    {
        submit.click();
    }
	
	public String titlemthd()
    {
        String title = driver.getTitle();
        return title;
    }



}
