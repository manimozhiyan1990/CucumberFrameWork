package stepDefinition;

import base.BasePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.AssertionFailedError;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pomPage.YatraPomPage;

import java.time.LocalDate;
import java.util.List;

public class YatraBookingStep {
    WebDriver driver;
    YatraPomPage page;


    @Given("user navigate to yatra home page")
    public void homePage() {
        driver = Hooks.driver;
        page = new YatraPomPage(driver);
    }

    @When("user should see yatra logo")
    public void userShouldSeeYatraLogo() {
        boolean logoDisplay = page.isYatraLogoDisplayed();
        System.out.println("yatra logo visible :" + logoDisplay);
        Assert.assertTrue("Yatra Logo is not Displayed:", page.isYatraLogoDisplayed());
    }

    @Then("page title should  contain {string}")
    public void pageTitleShouldContainYatra(String expectedTitle) {
        String actualTitle = driver.getTitle().toLowerCase();
        System.out.println("Title :" + actualTitle);
        Assert.assertTrue(expectedTitle, actualTitle.contains("yatra"));
    }

    @When("user click bus button")
    public void userClickBusButton() {
        page.busButtonClick();
    }

    @And("user enter the departure {string}and destination {string}")
    public void userEnterTheDeparture(String from, String to) {
        page.enterFromCity(from);
        page.enterToCity(to);
    }

    @And("user search journey date after {int} days from today")
    public void userClickJourneyDate(int day) {
        System.out.println("Bus Ticket Booking date....." + LocalDate.now());
      page.chooseTravellingDate(day);
    }

    @And("user click search button")
    public void userClickSearchButton() {
        page.searchButtonClick();
    }

    @And("user apply bus type filter{string}")
    public void userClickFilterIconAndChooseBusType(String bustype) throws InterruptedException {
        page.clickBusType(bustype);
        page.applyFilterClick();
    }
    @And("user search lowest price bus")
    public void userSearchLowestPriceBus() {
     page.findLowestPriceBus();
    }
    @And("user select seat")
    public void userSelectSeat() {
    page.selectSeat();
    }
    @And("user enter boarding and dropping point")
    public void userEnterBoardingAndDroppingPoint() {
     page.enterBoadingAndDroppingPoint();
    }
    @And("user enter passenger details {string} {string} {string} {string} {string}")
    public void userEnterPassengerDetails(String mail, String number, String name,String gender ,String age) {
        page.passengerDetails(mail, number, name, gender, age);
    }
    @Then("user proceeding to payment page")
    public void userProceedingToPaymentPage() {
        page.proceedForPayment();

        }

    }




