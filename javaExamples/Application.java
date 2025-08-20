package javaExamples;

interface WebDriver{
	
 public void openApp();
 public void closeApp();
}
class FirefoxDriver implements WebDriver{
	
	public void openApp() {
		
		System.out.println("firefox open application");
	}
	public void closeApp() {
		System.out.println("firefox close Application");
	}
}
class ChromeDriver implements WebDriver{
	
	public void openApp() {
		
		System.out.println("chrome open application");
	}
	public void closeApp() {
		System.out.println("chrome close Application");
	}
}
public class Application{
public static void main(String[] args) {

// access methods by using object directly from class
	
	FirefoxDriver fd = new FirefoxDriver();
	fd.openApp();
	fd.closeApp();
	
	ChromeDriver ch = new ChromeDriver();
	ch.openApp();
	ch.closeApp();
	
	// access object by using reference of the class
	
	WebDriver driver = new FirefoxDriver();
	driver.openApp();
	driver.closeApp();
	
	WebDriver driver1 = new ChromeDriver();
	driver1.openApp();
	driver1.closeApp();
	
	}
} 


