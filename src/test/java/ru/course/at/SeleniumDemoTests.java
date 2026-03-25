package ru.course.at;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SeleniumDemoTests {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        driver.get("https://www.bing.com");
    }
    @AfterEach
    public void tearDown() {
        driver.quit();
    }
    @Test
    public void test(){
        WebElement searchField = driver.findElement(By.xpath("//input[@id = 'sb_form_q']"));
        searchField.sendKeys("selenium");
        searchField.submit();
        WebElement searchPageField = driver.findElement(By.xpath("//input[@id = 'sb_form_q']"));
        assertEquals("selenium", searchPageField.getAttribute("value"));
    }
}
