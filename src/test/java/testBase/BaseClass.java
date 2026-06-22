package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager; //log4j
import org.apache.logging.log4j.Logger;//log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;//log4j
	public Properties p;
	
	@BeforeClass(groups= {"Sanity","Regression","Master"})//master group will execute all test case
	@Parameters({"os", "browser"})	//parameter name should be same as XML file provoded
	public void setup(@Optional("Windows")String os,@Optional("chrome")String br) throws IOException
	{
		FileReader file=new FileReader("./src//test//resources//config.properties");//reading properties file
		p=new Properties();//object creation done
		p.load(file);//loading the file
		
		logger=LogManager.getLogger(this.getClass()); //log4j2
		
		
		//Grid setup and execution is decided by proprties file
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))//checking the envirnment is local or not
		{
			DesiredCapabilities Descap=new DesiredCapabilities();
			
			if(os.equalsIgnoreCase("windows")) //comparing with XML to check OS is windows or not
			{
				Descap.setPlatform(Platform.WIN11); //launching the platform
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				Descap.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("no mathing OS");
				return;
			}
			switch(br.toLowerCase())//Comparing with XML file to check browser is chrome or not
			{
			case "chrome":Descap.setBrowserName("chrome"); break;
			case "edge":Descap.setBrowserName("MicrosoftEdge"); break;
			default:System.out.println("no matching browser"); return;
			}
			driver=new RemoteWebDriver(new URL("http://192.168.0.109:4444/wd/hub"),Descap);
			//this line is used to create a browser session on a remote machine (Node) through the Grid Hub.
			//remoteWebDriver is use to Run tests on another machine.	Run tests on Selenium Grid.	Run tests in Docker containers. and cloud systems
		}
			//Local Setup
			if(p.getProperty("execution_env").equalsIgnoreCase("local"))
			{
				switch(br.toLowerCase())
				{
				case "chrome" : driver=new ChromeDriver(); break;
				case "edge" : driver=new EdgeDriver();break;
				default : System.out.println("invalid browser");return;
				}
			}
					
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));//reading url from properties file
		driver.manage().window().maximize();
	}
	
	
	@AfterClass(groups= {"Sanity","Regression","Master"})
	public void exitTest() 
	{
		driver.quit();
	}
	
	
	
	public String randomString ()
	{
		String generateString=RandomStringUtils.randomAlphabetic(5);
		return generateString;
		//this will generate random string data
	}
	public String randomNumber() 
	{
		String generateNumber=RandomStringUtils.randomNumeric(10);
		return generateNumber;
		//this will  geneate numaric data
	}
	public String randomAlphanumaric()
	{
		String generateString=RandomStringUtils.randomAlphabetic(5);
		String generateNumber=RandomStringUtils.randomNumeric(3);
		return(generateString+"@"+generateNumber);
		//this will generate alphanumaric data by combining two methods
	}
	
	
	
	
	
	public String captureScreen (String tname) throws IOException {
		
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs (OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname +"_" + timeStamp +".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		
		return targetFilePath;
	}
}
