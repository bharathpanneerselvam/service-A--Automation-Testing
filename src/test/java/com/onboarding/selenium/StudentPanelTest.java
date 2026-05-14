package com.onboarding.selenium;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class StudentPanelTest extends BaseTest {

    @Test
    void searchBoxWorks() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class,'nav-item')]//span[text()='Manage Student']")
        )).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("search-input")
        )).sendKeys("STU0001");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and text()='Search']")
        )).click();

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(By.className("msg-banner")),
                ExpectedConditions.visibilityOfElementLocated(By.className("student-card"))
        ));

        boolean bannerShown = !driver.findElements(By.className("msg-banner")).isEmpty();
        boolean cardShown   = !driver.findElements(By.className("student-card")).isEmpty();

        assertTrue(bannerShown || cardShown,
                "Expected either a message banner or student card to appear after search");
    }

    @Test
    void searchWithoutInputShouldNotTrigger() {
        driver.findElement(By.xpath("//span[text()='Manage Student']")).click();

        WebElement button = driver.findElement(By.xpath("//button[@type='submit']"));
        assertFalse(button.isEnabled());
    }

    @Test
    void invalidStudentSearchShowsError() {
        driver.findElement(By.xpath("//span[text()='Manage Student']")).click();

        driver.findElement(By.className("search-input")).sendKeys("INVALID123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("msg-banner")));

        String msg = driver.findElement(By.className("msg-banner")).getText();
        assertTrue(msg.contains("No student") || msg.contains("not reachable"));
    }

}