package com.saucedemo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InventoryPage {

    private static final Logger log = LogManager.getLogger(InventoryPage.class);

    private static final By PAGE_TITLE = By.cssSelector("[data-test='title']");
    private static final By INVENTORY_LIST = By.cssSelector("[data-test='inventory-list']");
    private static final By INVENTORY_ITEM = By.cssSelector("[data-test='inventory-item']");
    private static final By CART_ICON = By.id("shopping_cart_container");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    
    public boolean isLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(INVENTORY_LIST));
            log.info("Halaman inventory tampil");
            return true;
        } catch (TimeoutException e) {
            log.warn("Halaman inventory tidak tampil");
            return false;
        }
    }

    public String getTitle() {
        String title = driver.findElement(PAGE_TITLE).getText();
        log.info("Judul halaman: {}", title);
        return title;
    }

    public int getProductCount() {
        int count = driver.findElements(INVENTORY_ITEM).size();
        log.info("Jumlah produk: {}", count);
        return count;
    }

    public boolean isCartDisplayed() {
        log.info("Memeriksa icon cart");
        return isDisplayed(CART_ICON);
    }

    public boolean isMenuDisplayed() {
        log.info("Memeriksa tombol menu");
        return isDisplayed(MENU_BUTTON);
    }

    private boolean isDisplayed(By locator) {
        boolean displayed = driver.findElements(locator).stream().anyMatch(element -> element.isDisplayed());
        log.debug("Elemen {} tampil: {}", locator, displayed);
        return displayed;
    }
}
