package com.bookstore.BookAutomation;




import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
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

@Test
public void verifyAddingSameBookTwiceShowsCountTwo() {

    driver.get("https://bookstore.itfreesource.workers.dev/books/book_007");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    WebElement addButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-testid='detail-add-to-cart-btn']")
        )
    );

    // Add the same book two times
    addButton.click();

    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.cssSelector("[data-testid='cart-badge-count']")
    ));

    addButton.click();

    // Wait up to 5 seconds for the badge to change to 2
    try {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(
            ExpectedConditions.textToBe(
                By.cssSelector("[data-testid='cart-badge-count']"), "2")
        );
    } catch (TimeoutException e) {
        // badge did not become 2 - the assertion below will report it
    }

    String badgeText = driver.findElement(
        By.cssSelector("[data-testid='cart-badge-count']")).getText();

    Assert.assertEquals(badgeText, "2",
        "Cart count is not 2 after adding the same book twice");

    System.out.println("Cart count after adding same book twice: " + badgeText);
}


@Test
public void verifyCartCountRemainsAfterPageRefresh() {

    driver.get("https://bookstore.itfreesource.workers.dev/books/book_007");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    WebElement addButton = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-testid='detail-add-to-cart-btn']")
        )
    );

    addButton.click();

    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.cssSelector("[data-testid='cart-badge-count']")
    ));

    // Reload the page
    driver.navigate().refresh();

    boolean badgeShown;

    try {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='cart-badge-count']")
            )
        );
        badgeShown = true;
    } catch (TimeoutException e) {
        badgeShown = false;
    }

    Assert.assertTrue(badgeShown,
        "Cart count disappeared after refreshing the page");

    System.out.println("Cart count is still visible after refresh");
}
}