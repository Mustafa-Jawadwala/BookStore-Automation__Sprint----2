package com.bookstore.BookAutomation;


import org.testng.Assert;
import org.testng.annotations.Test;


public class BookStoreTest extends BaseTest {

    @Test
    public void verifyWebsiteTitle() {

        String title = driver.getTitle();

        System.out.println("Website Title: " + title);

        Assert.assertTrue(title.contains("Book Store"),
                "Website title is incorrect");
    }

    @Test
    public void verifyBookStoreURL() {

        String currentURL = driver.getCurrentUrl();

        System.out.println("Current URL: " + currentURL);

        Assert.assertTrue(currentURL.contains("/books"),
                "Book Store page did not open");
    }
}
