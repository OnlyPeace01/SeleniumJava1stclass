import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginToNdosiWebSite {

    WebDriver driver;
    //Web driver is used to open communication between code(locally) and the browser

    @Test
    public void loginWithValidDetails() throws InterruptedException {
     //this is a java method

        //setup
        driver = new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize(); //automatically maximizes based on screen size

        //open website
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();

        //enter email
        driver.findElement(By.id("login-email" )).sendKeys("kumalolethu@gmail.com");

        //enter password
        driver.findElement(By.id("login-password")).sendKeys("W@terme1on ");

        //enter the website
        driver.findElement(By.id("login-submit")).click();

        // how to assert (you can use anything that is shown on the dashboard to validate eg My courses
        //we are going to navigate to my courses.
        //im retrieving a string data type

        Thread.sleep(2000);

        String myCoursesText = driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).getText();
        //if you see my courses it means that it is displayed, if the element says not found it returns a boolean value.
        //declaration
        System.out.println(myCoursesText);
        //to display so you know it worked

        Assert.assertEquals(myCoursesText,"Welcome back, Lethukuthula! \uD83D\uDC4B");
    }
}
// @Test = marks that this method is a test method which means it can now be executed
//Supposed to open a browser, and it would not open
