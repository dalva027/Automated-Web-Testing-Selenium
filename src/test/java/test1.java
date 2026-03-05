import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.*;
import org.openqa.selenium.By; //open web elements
import  org.junit.After;
import  org.junit.Test;
import  org.junit.Before;
import org.openqa.selenium.support.ui.Select;

import java.util.NoSuchElementException;

public class test1 {
    private WebDriver driver;

    @Before //create chrome session
    public void setup(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize(); //important for non-responsive sites
    }
    @Test
    public void wbe(){
        //driver.get("https://www.google.com");
        driver.get("https://admlucid.com/Home/WebElements");
        //find element by ID and determine id its enabled
        driver.findElement(By.id("Button1")).isEnabled();
        //interact with element (click)
        driver.findElement(By.id("Button1")).click();
        driver.switchTo().alert().accept();
        //find element by name and determine if its enabled
        driver.findElement(By.name("Button2")).isEnabled();

        //Enter text text box
        driver.findElement(By.id("Text1")).clear();
        driver.findElement(By.id("Text1")).sendKeys("Hi Welcome to Testing");

        //Enter text text area
        driver.findElement(By.id("TextArea1")).clear();
        driver.findElement(By.id("TextArea1")).sendKeys("This the other text area in the web site");


        //implementing logic with element status
        if(!driver.findElement(By.id("Radio1")).isSelected()){
            driver.findElement(By.id("Radio1")).click();
            //driver.switchTo().alert().accept();
        }else {
            System.out.println("Element is selected");
        }

        //Open and upload file
        //driver.findElement(By.id("File1")).sendKeys("C:\\Users\\Damian\\Documents\\img1.png");

        //Filling out form
        driver.findElement(By.name("Name")).clear();
        driver.findElement(By.name("Name")).sendKeys("Joe");
        driver.findElement(By.name("EMail")).clear();
        driver.findElement(By.name("EMail")).sendKeys("heyimjoe@sel.com");
        driver.findElement(By.name("Telephone")).clear();
        driver.findElement(By.name("Telephone")).sendKeys("1846556222");
        driver.findElement(By.xpath("/html/body/div/main/form/p[4]/input[1]")).click();
//        //Scroll down if neccesary
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
        // Drop menus
        Select drpAge1 = new Select(driver.findElement(By.name("age")));
        drpAge1.selectByVisibleText("12");
        Select drpSer = new Select(driver.findElement(By.name("Service")));
        drpSer.selectByVisibleText("Child Care");
        driver.findElement(By.name("Submit")).click();
        try {
            Thread.sleep(2000);
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }
        driver.switchTo().alert().accept();


    }


    @After
    public void teardown(){
        //driver.quit();
    }
}
