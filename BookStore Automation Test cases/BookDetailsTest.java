package com.bookstore.BookAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BookDetailsTest extends BaseTest {

    @Test
    public void verifyBookTitle() {

        driver.get("https://bookstore.itfreesource.workers.dev/books/book_007");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement title = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='detail-book-title']")
            )
        );

        Assert.assertEquals(title.getText(),
            "The Pragmatic Programmer: 20th Anniversary Edition");

        System.out.println("Book title verified");
    }

    @Test
    public void verifyBookAuthor() {

        driver.get("https://bookstore.itfreesource.workers.dev/books/book_007");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement author = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='detail-author']")
            )
        );

        Assert.assertTrue(author.getText().contains("Robert C. Martin"));

        System.out.println("Book author verified");
    }

    @Test
    public void verifyBookISBN() {

        driver.get("https://bookstore.itfreesource.workers.dev/books/book_007");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement isbn = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='detail-isbn']")
            )
        );

        Assert.assertEquals(isbn.getText(), "978-0135957059");

        System.out.println("Book ISBN verified");
    }

    @Test
    public void verifyBookDetailsTabs() {

        driver.get("https://bookstore.itfreesource.workers.dev/books/book_007");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement overview = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[text()='Overview & Topics']")
            )
        );

        WebElement specifications = driver.findElement(
            By.xpath("//*[text()='Specifications']")
        );

        WebElement reviews = driver.findElement(
            By.xpath("//*[starts-with(text(),'Reviews')]")
        );

        Assert.assertTrue(overview.isDisplayed());
        Assert.assertTrue(specifications.isDisplayed());
        Assert.assertTrue(reviews.isDisplayed());

        System.out.println("Book detail tabs verified");
    }

    @Test
    public void invalidBookIdShouldNotShowBookDetails() {

        // book_999999 is a book id that does not exist in the store
        driver.get("https://bookstore.itfreesource.workers.dev/books/book_999999");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean titleShown;

        try {
            wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[data-testid='detail-book-title']")
                )
            );
            titleShown = true;
        } catch (TimeoutException e) {
            // Title never appeared - this is the correct behaviour
            titleShown = false;
        }

        Assert.assertFalse(titleShown,
            "Book details page opened for a book id that does not exist");

        System.out.println("Invalid book id does not show a book detail page");
    }
}