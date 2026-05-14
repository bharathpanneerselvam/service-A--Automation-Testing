package com.onboarding.selenium;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class UploadZoneTest extends BaseTest {

    @Test
    void uploadPageLoads() {
        driver.findElement(By.xpath("//span[text()='Upload CSV']")).click();

        assertTrue(driver.findElement(By.className("drop-zone")).isDisplayed());
    }

    @Test
    void uploadZoneClickable() {
        driver.findElement(By.xpath("//span[text()='Upload CSV']")).click();

        WebElement dropZone = driver.findElement(By.className("drop-zone"));
        assertTrue(dropZone.isDisplayed());
    }

    @Test
    void invalidFileUploadShowsError() {
        driver.findElement(By.xpath("//span[text()='Upload CSV']")).click();

        WebElement input = driver.findElement(By.xpath("//input[@type='file']"));

        input.sendKeys("C:\\Users\\Bharath\\Desktop\\test.txt.txt");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("drop-error")));

        WebElement error = driver.findElement(By.className("drop-error"));
        assertTrue(error.getText().contains("Please upload a .csv file"));
    }
}