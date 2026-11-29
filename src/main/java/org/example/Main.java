package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

////        תרגיל 1
////        כניסה לאתר
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://automation.co.il/tutorials/selenium/demo1/indexID.html");
////        הכנסת שם פרטי, משפחה ואימיל
//        driver.findElement(By.id("firstname")).sendKeys("yehudit");
//        driver.findElement(By.id("lastname")).sendKeys("cohen");
//        driver.findElement(By.id("email")).sendKeys("udt3496@gmail.com");
////        הקלקה על כפתור next
//        driver.findElement(By.id("next")).click();
////        בחירת רמה של מפתח האוטומציה
//        driver.findElement(By.id("Beginner")).click();
////        הקלקה על כפתור next
//        driver.findElement(By.id("next")).click();
////        הכנסת כתובת מלאה
//        driver.findElement(By.id("streetname")).sendKeys("Shagat Aryeh");
//        driver.findElement(By.id("streetnumber")).sendKeys("1");
//        driver.findElement(By.id("city")).sendKeys("Modi'in Ilit");
////        הקלקה על כפתור finish
//        driver.findElement(By.id("finish")).click();
//
//        System.out.println("סיום, הפעולה התבצעה בהצלחה!");
//
//        driver.close();

////        תרגיל 2
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://automation.co.il/tutorials/selenium/demo1/indexID.html");
////        הכנסת שתי תווים בשם פרטי ומשפחה
//        driver.findElement(By.id("firstname")).sendKeys("yt");
//        driver.findElement(By.id("lastname")).sendKeys("co");
////        הכנסת אימיל לא ולידי
//        driver.findElement(By.id("email")).sendKeys("udt3496");
////        הקלקה על next
//        driver.findElement(By.id("next")).click();
////        בדיקה שיש הודעות אזהרה מתאימות
//        String errorFirstname = driver.findElement(By.id("firstname-error")).getText();
//        String errorLastname = driver.findElement(By.id("lastname-error")).getText();
//        String errorEmail = driver.findElement(By.id("email-error")).getText();
//        System.out.println("ההודעה שמופיעה לאחר הכנסת שם פרטי פחות מ3 תווים: "+errorFirstname);
//        System.out.println("ההודעה שמופיעה לאחר הכנסת שם משפחה פחות מ3 תווים: "+errorLastname);
//        System.out.println("ההודעה שמופיעה לאחר הכנסת כתובת אימיל לא ולידי: "+errorEmail);
//
//        driver.close();


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automation.co.il/tutorials/selenium/demo1/indexID.html");
//        הכנסת שם פרטי, משפחה ואימיל
        driver.findElement(By.id("firstname")).sendKeys("yehudit");
        driver.findElement(By.id("lastname")).sendKeys("cohen");
        driver.findElement(By.id("email")).sendKeys("udt3496@gmail.com");
//        הקלקה על כפתור next
        driver.findElement(By.id("next")).click();
//        וידוא הלשונית Account
        String a = driver.findElement(By.className("moving-tag")).getText();
        String b = "Account";
//       בחירת רמה של מפתח האוטומציה
        driver.findElement(By.id("Beginner")).click();
//       הקלקה על כפתור next
        driver.findElement(By.id("next")).click();
//       הכנסת כתובת מלאה
        driver.findElement(By.id("streetname")).sendKeys("Shagat Aryeh");
        driver.findElement(By.id("streetnumber")).sendKeys("1");
        driver.findElement(By.id("city")).sendKeys("Modi'in Ilit");
//       הקלקה על כפתור finish
        driver.findElement(By.id("finish")).click();
//       בדיקת ההודעה הירוקה
        String massage = driver.findElement(By.id("bs-calltoaction bs-calltoaction-success")).getText();
        System.out.println("ההודעה הירוקה מכילה את הטקסט הבא: " + massage);

        System.out.println("השלב אינו נכון");

        driver.close();
    }
}