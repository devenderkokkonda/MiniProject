package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class JobPage {

    WebDriver driver;

    // Navigation
    By adminTab = By.xpath("//span[normalize-space()='Admin']");
    By jobMenu = By.xpath("//span[normalize-space()='Job']");
    By jobTitles = By.xpath("//a[normalize-space()='Job Titles']");

    // Form
    By addBtn = By.xpath("//button[contains(.,'Add')]");
    By jobTitleField = By.xpath("//div[@class='oxd-form-row']//input");
    By jobDescription = By.xpath("//textarea[@placeholder='Type description here']");
    By noteField = By.xpath("//textarea[@placeholder='Add note']");
    By saveBtn = By.xpath("//button[@type='submit']");

    public JobPage(WebDriver driver) {
        this.driver = driver;
    }


    public void navigateToJob() {

        WaitUtils.waitForClickable(driver, adminTab).click();
        WaitUtils.slowDown(2);

        WaitUtils.waitForClickable(driver, jobMenu).click();
        WaitUtils.slowDown(2);

        WaitUtils.waitForClickable(driver, jobTitles).click();
        WaitUtils.slowDown(2);
    }


    public void addJob(String jobName, String descriptionText, String noteText) {

        WaitUtils.waitForClickable(driver, addBtn).click();
        WaitUtils.slowDown(2);

        WaitUtils.waitForVisibility(driver, jobTitleField).sendKeys(jobName);
        WaitUtils.slowDown(2);

        WaitUtils.waitForVisibility(driver, jobDescription)
                .sendKeys(descriptionText);
        WaitUtils.slowDown(2);

        WaitUtils.waitForVisibility(driver, noteField)
                .sendKeys(noteText);
        WaitUtils.slowDown(2);

        WaitUtils.waitForClickable(driver, saveBtn).click();
    }
}