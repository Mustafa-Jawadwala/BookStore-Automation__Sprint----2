package com.bookstore.BookAutomation;


import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BookSearchTest extends BaseTest {

    @Test
    public void verifySearchFieldIsDisplayed() {

        WebElement searchBox = driver.findElement(
            By.xpath("//input[contains(@placeholder,'Search by title')]"));

        Assert.assertTrue(searchBox.isDisplayed());

        System.out.println("Search field is displayed");
    }

    @Test
    public void searchExistingBook() {

        WebElement searchBox = driver.findElement(
            By.xpath("//input[contains(@placeholder,'Search by title')]"));

        searchBox.sendKeys("Learning JavaScript Design Patterns");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement book = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Learning JavaScript Design Patterns')]")
            )
        );

        Assert.assertTrue(book.isDisplayed());

        System.out.println("Existing book search successful");
    }

    @Test
    public void clearSearchField() {

        WebElement searchBox = driver.findElement(
            By.xpath("//input[contains(@placeholder,'Search by title')]"));

        searchBox.sendKeys("Learning JavaScript Design Patterns");

        searchBox.clear();

        Assert.assertEquals(searchBox.getAttribute("value"), "");

        System.out.println("Search field cleared successfully");
    }

    @Test
    public void searchNonExistingBookShouldHideBook() {

        // Type a meaningless word that no book title can contain
        WebElement searchBox = driver.findElement(
            By.xpath("//input[contains(@placeholder,'Search by title')]"));

        searchBox.sendKeys("zzzzqqqq12345");

        // Wait up to 10 seconds for the real book to disappear from the page
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean bookStillShown;

        try {
            wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Learning JavaScript Design Patterns')]")
                )
            );
            bookStillShown = false;
        } catch (TimeoutException e) {
            // The book stayed on the page for the whole 10 seconds
            bookStillShown = true;
        }

        Assert.assertFalse(bookStillShown,
            "A book that does not match the search text is still shown");

        System.out.println("Non-matching book is hidden for an invalid search");
    }
}