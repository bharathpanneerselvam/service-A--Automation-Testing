package com.onboarding.selenium;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

class StudentTableTest extends BaseTest {

    @Test
    void studentPageLoads() {
        driver.findElement(By.xpath("//span[text()='All Students']")).click();

        assertTrue(driver.findElement(By.className("content-area")).isDisplayed());
    }

    @Test
    void tableHeadersAreVisible() {
        driver.findElement(By.xpath("//span[text()='All Students']")).click();

        assertTrue(driver.findElement(By.xpath("//th[text()='Student ID']")).isDisplayed());
        assertTrue(driver.findElement(By.xpath("//th[text()='Name']")).isDisplayed());
    }

    @Test
    void editButtonExistsIfDataPresent() {
        driver.findElement(By.xpath("//span[text()='All Students']")).click();

        if (!driver.findElements(By.className("btn-edit")).isEmpty()) {
            assertTrue(driver.findElement(By.className("btn-edit")).isDisplayed());
        }
    }

    @Test
    void deleteButtonExistsIfDataPresent() {
        driver.findElement(By.xpath("//span[text()='All Students']")).click();

        if (!driver.findElements(By.className("btn-delete")).isEmpty()) {
            assertTrue(driver.findElement(By.className("btn-delete")).isDisplayed());
        }
    }
}