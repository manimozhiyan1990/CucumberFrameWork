package stepDefinition;

import base.BasePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class FaceBookLoginStep {

    WebDriver driver;
    WebDriverWait wait;
    BasePage base ;


    @Given("user navigate Facebook home page")
    public void user_navigate_facebook_home_page() throws IOException {
        driver = new ChromeDriver();
        base = new BasePage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        base.takeScreenshot("image 1");
    }

    @When("user enter username and password")
    public void userEnterUsernameAndPassword() throws InterruptedException {
        WebElement username = driver.findElement(By.name("email"));
        username.click();
        username.sendKeys("manimozhiyan");
        WebElement password = driver.findElement(By.name("pass"));
        password.click();
        password.sendKeys("123235252");

    }

    @And("user click the login button")
    public void userClickTheLoginButton() {
     wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement loginButton = driver.findElement(By.xpath("//div[@aria-label='Log in']"));
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();

    }

    @Then("user see verification page")
    public void userSeeTheVerificationPage() {
        String title = driver.getTitle();
        System.out.println("Title =" + title);
        String expectedTitle = "Facebook";
        Assert.assertTrue(title.toLowerCase().contains("facebook"));
        Assert.assertEquals(expectedTitle, title);
    }

    @Then("user should navigate to user homepage")
    public void userShouldNavigateToUserHomepage() {
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current Url:" + currentUrl);
    }

    @Then("user should see validation message")
    public void userShouldSeeValidationMessage() {
        WebElement errorMsgElement = driver.findElement(By.xpath("//span[contains(text(),'connected to an account.')]"));
        String errorMsg = errorMsgElement.getText();
        System.out.println("Error Msg:" + errorMsg);
        Assert.assertTrue(errorMsg.contains("account"));

    }
}

