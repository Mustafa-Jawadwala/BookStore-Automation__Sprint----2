package com.bookstore.BookAutomation;




import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;



public class CartTest extends BaseTest {


@Test
public void verifyAddBookToCart() {

    driver.get("https://bookstore.itfreesource.workers.dev/books/book_007");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    WebElement addButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-testid='detail-add-to-cart-btn']")
        )
    );

    addButton.click();

    WebElement cartCount = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("[data-testid='cart-badge-count']")
        )
    );

    Assert.assertTrue(Integer.parseInt(cartCount.getText()) > 0);

    System.out.println("Book added to cart successfully");
}


@Test
public void verifyQuantityIncrease() {

    driver.get("https://bookstore.itfreesource.workers.dev/books/book_007");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.cssSelector("[data-testid='detail-book-title']")
    ));

    

   

    
}
}
