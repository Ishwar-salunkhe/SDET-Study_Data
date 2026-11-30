//"Selenium WebDriver follows a client-server architecture.
//We write our test script using the Selenium WebDriver API, for example in Java.
//The WebDriver API communicates using the W3C WebDriver protocol with the browser-specific driver, such as ChromeDriver or GeckoDriver.
//The browser driver then communicates with the actual browser and performs the requested action.
//The response is sent back through the same communication path to our test script."

//Handling of Multiple Windows
Set<String> windows = driver.getWindowHandles();
for (String windowIDs : windows) {

    driver.switchTo().window(windowIDs);
    String title = driver.getTitle();
    if (title.contains("Google")) {
        System.out.println("Required window found");
        break;
    }
}

driver.switchTo().window(parentWindow);
switchTo().defaultContent(); //switch to main page

//Same Logic as above for New tabs 
WebElement openTabButton=driver.findElement(By.xpath("//button[text()='New Tab']"));
openTabButton.click();
Set<String> tabIds=driver.getWindowHandles();
for(String id:tabIds)
 {
    driver.switchTo().window(id);
    String pageTitle=driver.getTitle();
    if(pageTitle.contains("SDET-QA Blog"))
         {
            System.out.println("We are on the correct page :"+pageTitle);
            break;
        }
    }

//Explicit Wait
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.elementToBeClickable(By.id("login")));

//we can use like below when we have store element in the variable
// Wait until element is visible
wait.until(ExpectedConditions.visibilityOf(sampleEle));

// Wait until element is clickable
wait.until(ExpectedConditions.elementToBeClickable(sampleEle));

// Wait until element becomes invisible
wait.until(ExpectedConditions.invisibilityOf(sampleEle));

// Wait until element is selected (checkbox/radio button)
wait.until(ExpectedConditions.elementToBeSelected(sampleEle));

//IMplicitly Wait
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//Fluient Waits
//Fluent: explicit wait with custom polling interval and ignored exceptions
//Fluent Wait is a type of wait that checks for a condition repeatedly at specified intervals
 //until the condition is met or the maximum timeout is reached.
Wait<WebDriver> wait = new FluentWait<>(driver)
        .withTimeout(Duration.ofSeconds(30))
        .pollingEvery(Duration.ofSeconds(2))
        .ignoring(NoSuchElementException.class);


//All Driver Methods
1. driver.get()
2. driver.getTitle()
3. driver.getCurrentUrl()
4. driver.getPageSource()
5. driver.findElement()
6. driver.findElements()
7. driver.getWindowHandle()
8. driver.getWindowHandles()
9. driver.navigate().to()
10. driver.navigate().back()
11. driver.navigate().forward()
12. driver.navigate().refresh()
13. driver.switchTo().window()
14. driver.switchTo().frame()
15. driver.switchTo().parentFrame()
16. driver.switchTo().defaultContent()
17. driver.switchTo().alert()
18. driver.manage().window().maximize()
19. driver.manage().window().minimize()
20. driver.manage().window().fullscreen()
21. driver.manage().window().getSize()
22. driver.manage().window().setSize()
23. driver.manage().timeouts().implicitlyWait()
24. driver.manage().timeouts().pageLoadTimeout()
25. driver.manage().timeouts().scriptTimeout()
26. driver.manage().getCookies()
27. driver.manage().getCookieNamed()
28. driver.manage().addCookie()
29. driver.manage().deleteCookie()
30. driver.manage().deleteCookieNamed()
31. driver.manage().deleteAllCookies()
32. driver.close()
33. driver.quit()


//===>All Elements Methods
1. element.click()
2. element.sendKeys()
3. element.clear()
4. element.getText()
5. element.getAttribute()
6. element.getDomAttribute()
7. element.getDomProperty()
8. element.getTagName()
9. element.isDisplayed()
10. element.isEnabled()
11. element.isSelected()
12. element.getCssValue()
13. element.getLocation()
14. element.getSize()
15. element.getRect()
16. element.submit()

//====>Alert handling
Alert alert = driver.switchTo().alert();
alert.accept();        // Click OK
alert.dismiss();       // Click Cancel
alert.getText();       // Get alert message
alert.sendKeys("Text"); // Enter text in prompt 

//To Print and Get All Dropdown Options
WebElement drp = driver.findElement(By.xpath("path"));
Select ss = new Select(drp);
List<WebElement> allDrpOptions = ss.getOptions();
for (WebElement option : allDrpOptions)
{
    String optionName = option.getText();
    System.out.println(optionName);
}

//To Check Dropdown is Multi option and select Multiple Options
if(ss.isMultiple())
{
	ss.selectByVisibleText("India");
	ss.selectByVisibleText("USA");
}

//TakesScreenshot Code
TakesScreenshot ts = (TakesScreenshot) driver;
File source = ts.getScreenshotAs(OutputType.FILE);
File destination = new File("C:\\Screenshots\\test.png");
FileHandler.copy(source, destination)

//If we want to capture with date and time then
String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
File dest = new File("D:\\selenium\\screenshot_" + dateTime + ".png");
);

//To Locate and Get the count of all Links
List<WebElement> allLinks = driver.findElements(By.tagName("a"));

//Java script executor
JavascriptExecutor js= (JavascriptExecutor) driver;  //Type casting becuase driver is variable of WebDriver and if we want to use the same then we need to typecast
js.executeScript("arguments[0].scrollIntoView(true);",uploadFileText);
js.executeScript("arguments[0].click();",name);
js.executeScript("arguments[0].value='testJava';",name);
js.executeScript("window.scrollBy(0, 500);"); //Scroll By pixel

//Xapth and Xpath axex
//xpath by contains
//div[contains(text(),'Order food & groceries.')]
//button[contains(@id,'submit')]

//How to get all Cell values from table OR How to handle table
   List<WebElement> tableAllCellValues =driver.findElements(By.xpath("//table[@name='BookTable']//tbody//tr//td"));
   for(WebElement cellValues:tableAllCellValues)
    {
      System.out.println(cellValues.getText());
    }
      System.out.println(tableAllCellValues.size());  //Get size of table cell values

//To get All Column Name
//th= Table header
List<WebElement> tableHeaderRow =driver.findElements(By.xpath("//table[@name='BookTable']//tbody//tr[1]//th"));
for(WebElement allColumnName:tableHeaderRow)
    {
       System.out.println(allColumnName.getText());
    }

//File Upload using send Keys  \n= new line charcter
WebElement uploadFileButton = driver.findElement(By.xpath("//input[@type='file' and @id='multipleFilesInput']"));
uploadFileButton.sendKeys("C:\\Screenshot\\imageNo1.png");  //For single file
uploadFileButton.sendKeys("C:\\Screenshot\\imageNo1.png\n" +"C:\\Screenshot\\imageNo2.png"); //For Multiple files

1. sendKeys()  → Best and recommended approach
2. Robot Class → When a native file popup must be handled
3. AutoIT      → Mainly for Windows native popup handling


 //Check file is exist or not
String path = "D:\\AutomationTestdata\\testData.xlsx";
File file = new File(path);
System.out.println(file.exists());

//To Read the Data from excel sheet
String excelDataSheet = "D:\\AutomationTestdata\\testData.xlsx";
FileInputStream file= new FileInputStream(excelDataSheet);  //FileInputStream opens the Excel file so that Java can read the data from it.
XSSFWorkbook workbook = new XSSFWorkbook(file);
XSSFSheet sheet =workbook.getSheet("Sheet");
String cellValue=sheet.getRow(1).getCell(0).getStringCellValue();
System.out.println(cellValue);

//Similar we ave another method to get the Numeric Value
String cellValue=sheet.getRow(1).getCell(0).getNumericCellValue();

//At the end we can close the file and workbook
workbook.close();
file.close();

//We can have one Utils class Common method to read and get the data from excel sheet
   public static String getCellData(String filePath, String sheetName,int rowNum, int cellNum)
	//More logic will be there but added here at high level only, It will rec 4 parameters
//Calling in the page classes
public class LoginPage {
    String filePath = "TestData/LoginData.xlsx";
	
    public void enterLoginDetails() {
        String username = ExcelUtils.getCellData(
            filePath, "Login", 1, 0);
        String password = ExcelUtils.getCellData(
            filePath, "Login", 1, 1);	   
	   

//Exceptions In selenium
NoSuchElementException -> //Locator incorrect, Element is not present in the DOM, Page is not loaded properly, Element is inside the frame
StaleElementReferenceException
ElementNotInteractableException -> //Selenium finds the element, but cannot interact with it.
//Selenium finds the element, but cannot interact with it.
//Element is Disabled, Hidden
 NoSuchWindowException ->//Selenium tries to switch to or interact with a browser window that does not exist.
 NoAlertPresentException
 ElementClickInterceptedException -> //It occurs when Selenium tries to click an element, but another element is covering/intercepting the click.
   /* //More Possible reasons
    -Popup/modal is covering the element
    -Loader/spinner is still displayed

    */

/*	
//How to Handle Stale element Reference Excpetion
StaleElementReferenceException occurs when the WebElement we previously located is no longer 
attached to the current DOM, usually because the page or element was refreshed, updated, or re-rendered.
We can handle it by locating the element again, using explicit waits, or retrying the operation.
*/
	//Example
WebElement loginButton = driver.findElement(By.id("login"));
driver.navigate().refresh();
loginButton.click();  // ❌ StaleElementReferenceException
//handle this using below approch
//1.Relocate the elment
//2.By Using explicit wait
//3.Retry using try-catch
	

//Frame and Iframe handling
 driver.switchTo().frame(0);
 driver.switchTo().frame("loginFrame"); //By ID or Name
 WebElement frame = driver.findElement(By.id("loginFrame"));
 driver.switchTo().frame(frame);  //As webelement

 //Sample code by me
driver.switchTo().frame("courses-iframe");
WebElement courseLink=driver.findElement(By.xpath("(//a[text()='Courses'])[1]"));
courseLink.click();
WebElement productText=driver.findElement(By.xpath("//h2[text()='Browse products']"));
WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
wait.until(ExpectedConditions.visibilityOf(productText));
if(productText.isDisplayed())
{
    System.out.println("We are on the frame");
}

driver.switchTo().defaultContent(); //Go back to main Page
    

//Drag And Drop Element
WebElement dragElement =driver.findElement(By.xpath("//div[@id='draggable']"));
WebElement dropEle =driver.findElement(By.xpath("//div[@id='draggable']"));   
Actions act= new Actions(driver);
act.dragAndDrop(dragElement,dropEle).build().perform();

//Relative Locators in selenium 4
WebElement password = driver.findElement(By.id("password"));
WebElement username = driver.findElement(
    RelativeLocator.with(By.tagName("input")).above(password)
);
//others are as below
//below();  toLeftOf();  toRightOf();  near();
		
		

		

//To Select All Checkboxex
List<WebElement> checkboxes =driver.findElements(By.xpath("//input[contains(@value,'day') and @type='checkbox']"));
for(WebElement checkbox:checkboxes)
    {
        checkbox.click();
     }

//To Select first 3 checkboxex
List<WebElement> checkboxes =driver.findElements(By.xpath("//input[contains(@value,'day') and @type='checkbox']"));
 for(int i=0; i<=2; i++)
    {
       checkboxes.get(i).click();
    }

//To Select last 3 checkboxex
List<WebElement> checkboxes =driver.findElements(By.xpath("//input[contains(@value,'day') and @type='checkbox']"));
 for(int i=checkboxes.size()-1; i>=4; i--)  //either you can start from last one or start from 4th Iteration
    {
       checkboxes.get(i).click();
    }

//Keyboard Keys Actions
driver.findElement(By.id("search")).sendKeys("Selenium", Keys.ENTER);

//By Actions class
Actions actions = new Actions(driver);
actions.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
actions.sendKeys(Keys.ENTER);
actions.doubleClick(element).perform();
actions.contextClick(element).perform();
actions.scrollByAmount(0, 500).perform();		
		

//Page class sample with Page factory
public class HRM_LoginPage {

    WebDriver driver;

   //Locators
    @FindBy(xpath="//input[@placeholder='Username']")
    private WebElement usernameInput;

    @FindBy(xpath="//input[@placeholder='Password']")
    private WebElement passwordInput;

    @FindBy(xpath="//button[normalize-space(.)='Login']")
    private WebElement loginButton;

    //Constructor
   public HRM_LoginPage(WebDriver driver){
       this.driver=driver;
       PageFactory.initElements(driver,this);
   }

   //Actions Methods
   public void enterUsername(String username){
       usernameInput.sendKeys("Admin");
   }

   public void enterPassword(String password){
       passwordInput.sendKeys("admin123");
   }

   public void clickOnLoginButton(){
     loginButton.click();
   }

//How to Open chromebrowser in Incognito
ChromeOptions option= new ChromeOptions();
option.addArguments("--incognito");
WebDriver driver= new ChromeDriver(option);

//What is shadow DOM?
//-> Shadow DOM is part of main DOM page but it is completly seperate and it is used to Encapsulate the HTML elements
//Shadow Element Handling //Hieracrhy - Shadow Host-> Shadow Root-> Shadow Element
// Locate the shadow host
WebElement shadowHost = driver.findElement(By.cssSelector("#shadow-host"));
// Access the Shadow DOM
SearchContext shadowRoot = shadowHost.getShadowRoot();
// Locate the element inside Shadow DOM
WebElement element = shadowRoot.findElement(By.cssSelector("#username"));
element.sendKeys("Ishwar");

//PageFactory
//We use PageFactory with POM to simplify WebElement initialization and keep locators and actions organized.
//Using @FindBy makes the Page Class cleaner and reduces repetitive driver.findElement() calls. 
//However, PageFactory is optional; POM can also be implemented using By locator

//Sample BDD+SElenium+Java Framework Login Test

Feature:Login Test 
Scenario Outline: Login test with Valid Credentials
    
Given User is on the login page
When User enter the username as "<username>"
And User enter the password as "<password>"
And User click on the login button
Then Verify user landed to home page and page title as "<expectedTitle>"

Examples:
|username| password | expectedTitle |
|test    | test123  |Device Details |

//Page Class
public class LoginPage{
	
	WebDriver driver;
	public LoginPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);	
	}
	
    //locators
	@FindBy(xpath="//input[@id='username']"
	private WebElement username;
	
	@FindBy(xpath="//inoputcscsc")
	private WebElement password;
	
	@FindBy(xpath="loginButton")
	private WebElement loginButton;
	
	//Action Methods
	public void launchApp(){
	//this will be perform from Hooks class
	}
	
	public void enterUsername(String username){
		username.sendKeys(username);
	}
	
	public void enterPass(String password){
		password.sendKeys(password);	
	}
	
	public void clickOnLoginButton(){
		loginButton.click();	
	}
	
	publiv String verifyDeviceDetailsPage(){
		return driver.getTitle();
	}
	
	
	//Step Defination class
	WebDriver driver;
    LoginPage login;
	
	@Given("User is on the login page")
	public void userIsOnLoginPage(){
		//this will be perform from Hooks class
	}
	
	@When("User enter the username as {string}")
	public void enterUsername(String username){
		login.enterUsername(username);
	}
	
	@And("User enter the password as {string}"){
		login.enterPass(password);
	}
	
	@And("User click on the login button"){
		login.clickOnLoginButton();
		
	@Then("Verify user landed to home page and page title as {string}"){
		Assert.assertEquals(login.verifyDeviceDetailsPage,expectedTitle);	
	}	
}

/* Q- If your app have 300 web pages then will you create 3oo page classes?
-> No, so here we are using Page object model to create seperate page classes but it is not mandatory type of things.
So here will devide the pages into some reusable component such as HeaderComponent, FooterComponenet, Menu Componnet and 
like wise will create the Page classes

Q- What happens if Implicit Wait and Explicit Wait are used together in the same Selenium test class?How will the script behave?
->It will increase the time to locate the element and will also increse the execution time as both time will be compound.

Q-Why we use Base class? why we can not use interface instead of base class?
-> Base class having the common and reusable methods which we can directly used in the other classes by exetnding that class
But interface having abstract method which having only method signature but implementation body is not there hence we used base class

Q-How will you automate the validation of font, color, CSS attributes, and position of a web element using Selenium?
-> We can check this using 
• getCssValue() -> to validate CSS properties like font, color, background, etc.
• getLocation() ->  to check the position of the element on the page
• getSize() ->  to verify the height and width of the element

Q-An element is visible but not clickable. How do you investigate?
->1.Check whether the element is enabled and visible using isDisplayed() and isEnabled().
2.Check if another element, such as a popup or overlay, is blocking the click.
3.Check whether the element is inside an iframe or if the page is still loading.
4.Use explicit waits with WebDriverWait and elementToBeClickable().
5.If necessary, scroll the element into view using JavascriptExecutor.
6.Sometime normal click is not working then in that case, will try to perform click using Javascript executor

Q-DOM?
-> Dom page will be crate at the run time

Q- How to handle Dynamic elements?
-By using xpath by contains
-By using xpath by start with //input[starts-with(@id, 'fullname' )]
-By using xpath axes

Q- What are the Test NG Assertion methods you have used?
Assert.assertEquals(actual, expected)	=> Checks whether two values are equal
Assert.assertNotEquals(actual, expected)	=> Checks whether two values are different
Assert.assertTrue(condition)	=> Passes if the condition is true
Assert.assertFalse(condition)

Q- You Have 500 test cases and It required 3 hr to execute, How you will reduce the execution time?
(Applicable for Both selenium as well as Playwright)
1. I will use the Parallel execution
2. I will devide the test cases into roups such as smoke, sanity etc and will run the particular pipeline
3.Will remove the hard Waits if we have used
4.Avoid UI login in every test: log in via API or reuse cookies
5.Run headless in CI

Q. How do you capture screenshots on failure?
Use a TestNG listener:
public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        // save with test name + timestamp, then attach to Extent/Allure report
    }







*/



