package com.saucedemo.dataproviders;

import com.saucedemo.utils.ExcelReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

public class LoginDataProvider {

    private static final Logger log = LogManager.getLogger(LoginDataProvider.class);

    private static final String LOGIN_DATA = "testdata/login-data.xlsx";

    @DataProvider(name = "loginData")
    public static Object[][] loginData() {
        List<Map<String, String>> rows = ExcelReader.read(LOGIN_DATA);
        log.info("Mengirim {} baris data ke test method", rows.size());
        Object[][] data = new Object[rows.size()][];
        for (int i = 0; i < rows.size(); i++) {
            Map<String, String> row = rows.get(i);
            data[i] = new Object[]{
                    row.get("testCase"),
                    row.get("username"),
                    row.get("password"),
                    row.get("expectedResult"),
                    row.get("scenario"),
                    row.get("expectedMessage")
            };
        }
        return data;
    }

    public static Map<String, String> getTestCase(String testCase) {
        log.info("Mengambil data {}", testCase);
        return ExcelReader.read(LOGIN_DATA).stream()
                .filter(row -> testCase.equals(row.get("testCase")))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(testCase + " tidak ada di " + LOGIN_DATA));
    }
}
