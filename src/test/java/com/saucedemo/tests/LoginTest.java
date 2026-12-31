package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.dataproviders.LoginDataProvider;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Map;

public class LoginTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(LoginTest.class);
    private static final String INVENTORY_URL = BASE_URL + "inventory.html";

    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void openLoginPage() {
        log.info("Menyiapkan halaman login");
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        loginPage.open(BASE_URL);
    }

    @Test(description = "Login valid divalidasi dengan Hard Assert")
    public void hardAssertLoginTest() {
        Map<String, String> validUser = LoginDataProvider.getTestCase("TC001");

        loginPage.login(validUser.get("username"), validUser.get("password"));

        log.info("Validasi hasil login dengan Hard Assert");
        Assert.assertTrue(inventoryPage.isLoaded(), "Halaman inventory tidak tampil setelah login");
        Assert.assertEquals(driver.getCurrentUrl(), INVENTORY_URL, "URL setelah login tidak sesuai");
        Assert.assertEquals(inventoryPage.getTitle(), "Products", "Judul halaman tidak sesuai");
    }

    @Test(description = "Isi halaman inventory divalidasi dengan Soft Assert")
    public void softAssertLoginTest() {
        Map<String, String> validUser = LoginDataProvider.getTestCase("TC001");

        loginPage.login(validUser.get("username"), validUser.get("password"));

        Assert.assertTrue(inventoryPage.isLoaded(), "Halaman inventory tidak tampil setelah login");

        log.info("Validasi isi halaman inventory dengan Soft Assert");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(driver.getTitle(), "Swag Labs", "Title browser tidak sesuai");
        softAssert.assertEquals(inventoryPage.getTitle(), "Products", "Judul halaman tidak sesuai");
        softAssert.assertEquals(inventoryPage.getProductCount(), 6, "Jumlah produk tidak sesuai");
        softAssert.assertTrue(inventoryPage.isCartDisplayed(), "Icon cart tidak tampil");
        softAssert.assertTrue(inventoryPage.isMenuDisplayed(), "Tombol menu tidak tampil");
        softAssert.assertAll();
    }

    @Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class,
            description = "Login dengan berbagai kombinasi data dari Excel")
    public void dataDrivenLoginTest(String testCase, String username, String password,
                                    String expectedResult, String scenario, String expectedMessage) {
        log.info("{} - {} | expected: {}", testCase, scenario, expectedResult);

        loginPage.login(username, password);

        log.info("Validasi hasil login {}", testCase);
        switch (expectedResult) {
            case "SUCCESS":
                Assert.assertTrue(inventoryPage.isLoaded(), testCase + ": halaman inventory tidak tampil");
                Assert.assertEquals(driver.getCurrentUrl(), INVENTORY_URL, testCase + ": URL tidak sesuai");
                Assert.assertEquals(inventoryPage.getTitle(), expectedMessage, testCase + ": judul tidak sesuai");
                break;
            case "FAILED":
                Assert.assertEquals(loginPage.getErrorMessage(), expectedMessage, testCase + ": pesan error tidak sesuai");
                Assert.assertEquals(driver.getCurrentUrl(), BASE_URL, testCase + ": user seharusnya tetap di halaman login");
                break;
            default:
                Assert.fail(testCase + ": expectedResult harus SUCCESS atau FAILED, bukan '" + expectedResult + "'");
        }
    }
}
