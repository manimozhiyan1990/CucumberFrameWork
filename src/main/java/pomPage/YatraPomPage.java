package pomPage;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class YatraPomPage extends BasePage {

    public YatraPomPage(WebDriver driver) {
        super(driver);
    }

    By yatraLogo = By.xpath("//img[@aria-label='Yatra Logo']");
    By busButton = By.xpath("//span[text()='Bus']");
    By depart = By.xpath("//div[contains(@aria-label,'Depart From')]");
    By departFrom = By.xpath("//input[@id='input-with-icon-adornment']");
    By destinationTo = By.xpath("//p[normalize-space()='Going To']");
    By travellingDate = By.id("BusBookingDate");
    By searchButton = By.xpath("//button[text()='Search']");
    By filtersButton = By.xpath("//span[text()='Filters']");
    By filter = By.xpath("//button[@aria-label='Apply Filters']");
    By selectBus = By.xpath("//div[text()='Select Seat'][1]");
    By EmailId = By.id("userEmail");
    By MobileNumber = By.id("userMobile");
    By travellerName = By.id("travellerName-0");
    By genderoption = By.id("gender-0");
    By ageOption = By.id("age-0");
    By proceedPayment = By.xpath("//button[normalize-space()='Proceed To Payment']");

    public boolean isYatraLogoDisplayed() {
        return waitForVisible(yatraLogo).isDisplayed();
    }

    public void busButtonClick() {
        driver.findElement(busButton).click();
    }

    public void enterFromCity(String city) {
        driver.findElement(depart).click();
        driver.findElement(departFrom).sendKeys(city);
        By boardingPoint = By.xpath("//div[contains(text(),'" + city + "')]");
        jsClick(boardingPoint);

    }

    public void enterToCity(String city) {

        driver.findElement(destinationTo).click();
        driver.findElement(departFrom).sendKeys(city);
        By droppingPoint = By.xpath("//div[contains(text(),'" + city + "')]");
        jsClick(droppingPoint);
    }

    public void chooseTravellingDate(int day) {
        driver.findElement(travellingDate).click();
        LocalDate date = LocalDate.now().plusDays(day);
        System.out.println("Travelling Date : " + date);
        int dayOfMonth = date.getDayOfMonth();
        driver.findElement(By.xpath("//div[text()='" + dayOfMonth + "']")).click();
    }

    public void searchButtonClick() {
        driver.findElement(searchButton).click();
    }

    public void clickBusType(String bustype) {
        driver.findElement(filtersButton).click();
        List<WebElement> busTypes = driver.findElements(By.xpath("//div[text()='Bus Type:']/following-sibling::label"));

        for (WebElement bus : busTypes) {
            String busOption = bus.getText().toLowerCase();
            System.out.println(busOption);

            if (busOption.equals(bustype.toLowerCase())) {
                WebElement busSelect = driver.findElement(By.xpath("//span[text()='" + bustype + "']"));
                jsClick(busSelect);
                break;
            }

        }

    }

    public void applyFilterClick() {
        jsClick(filter);
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }
    }

    public void findLowestPriceBus() {
        int lowestBusFare = Integer.MAX_VALUE;
        String lowestBusName = "";
        WebElement lowestBus = null;

        List<WebElement> allBusList = driver.findElements(By.xpath("//div[contains(@class,'srp-touple')]"));

        for (WebElement bus : allBusList) {

            String priceText = bus.findElement(By.xpath(".//div[contains(@class,'fs24')]/span[2]")).getText();

            priceText = priceText.replaceAll(",", "");
            if (priceText.isEmpty())
                continue;
            int busFare = Integer.parseInt(priceText);

            String busName = bus.findElement(By.xpath(".//div[contains(@class,'op-name')]")).getText();

            if (busFare < lowestBusFare) {
                lowestBusFare = busFare;
                lowestBusName = busName;
                lowestBus = bus;
                System.out.println("LOWEST BUS: " + lowestBusName + " →  Rs ₹ " + lowestBusFare);
                lowestBus.findElements(selectBus);
                jsClick(selectBus);
            }
        }

    }

    public void selectSeat() {
        WebElement seatselect = driver.findElement(By.xpath("//li[contains(@class,'sleeper Sleeper')]"));
        mouseHoverClick(seatselect);
    }

    public void enterBoadingAndDroppingPoint() {
        WebElement boardingPoint = driver.findElement(By.xpath("//label[contains(text(),'Boarding')]/following::select[1]"));
        selectByIndex(boardingPoint, 2);
        WebElement dropingPoint = driver.findElement(By.xpath("//label[contains(text(),'Dropping')]/following::select[1]"));
        selectByIndex(dropingPoint, 2);
        try {
            WebElement conformSeat = driver.findElement(By.xpath("//button[normalize-space()='Confirm Seats'] "));
            mouseHoverClick(conformSeat);
        } catch (Exception e) {
            System.out.println("Select seat button not visible ");
        }
    }

    public void passengerDetails(String email, String number, String name, String gender, String age) {
        driver.findElement(EmailId).sendKeys(email);
        driver.findElement(MobileNumber).sendKeys(number);
        driver.findElement(travellerName).sendKeys(name);

        WebElement selectGender = driver.findElement(genderoption);
        selectByText(selectGender, gender);

        WebElement selectAge = driver.findElement(ageOption);
        selectByText(selectAge, age);

    }

    public void proceedForPayment() {
        WebElement paymentBtn = driver.findElement(proceedPayment);
        paymentBtn.click();
        waitForUrlContains("payment");

        if (!driver.getCurrentUrl().contains("payment")) {
            throw new AssertionError("url is not on payment page");
        }
    }
}