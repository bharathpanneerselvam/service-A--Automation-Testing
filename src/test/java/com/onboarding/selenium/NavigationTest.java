package com.onboarding.selenium;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

class NavigationTest extends BaseTest {

    @Test
    void appLoadsDashboard() {
        String title = driver.findElement(By.className("page-title")).getText();
        assertEquals("Dashboard", title);
    }

    @Test
    void navigateToUploadPage() {
        driver.findElement(By.xpath("//span[text()='Upload CSV']")).click();
        String title = driver.findElement(By.className("page-title")).getText();
        assertEquals("Upload CSV", title);
    }

    @Test
    void navigateToStudentRecords() {
        driver.findElement(By.xpath("//span[text()='All Students']")).click();
        String title = driver.findElement(By.className("page-title")).getText();
        assertEquals("All Students", title);
    }

    @Test
    void navigateToManageStudent() {
        driver.findElement(By.xpath("//span[text()='Manage Student']")).click();
        String title = driver.findElement(By.className("page-title")).getText();
        assertEquals("Manage Student", title);
    }

    @Test
    void sidebarToggleWorks() {
        driver.findElement(By.className("sidebar-toggle")).click();

        WebElement sidebar = driver.findElement(By.className("app-shell"));
        assertTrue(sidebar.getAttribute("class").contains("sidebar-collapsed"));
    }

    @Test
    void refreshButtonWorks() {
        driver.findElement(By.className("icon-btn")).click();
        assertTrue(driver.findElement(By.className("page-title")).isDisplayed());
    }

}