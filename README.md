# SauceDemo Listener & Report

Automation test login [SauceDemo](https://www.saucedemo.com/) dengan TestNG Listener, Extent Reports, dan Log4j2. Dibangun dengan Java, Gradle, dan Selenium WebDriver.

## Kebutuhan

- JDK 17 sampai 24
- Google Chrome
- Koneksi internet

## Cara menjalankan

**IntelliJ IDEA:** buka folder project, tunggu Gradle selesai sync, lalu klik kanan `testng.xml` dan pilih `Run`.

**Terminal**

```
gradlew.bat test
```

Di macOS atau Linux: `./gradlew test`

## Hasil

| File | Isi |
|---|---|
| `reports/ExtentReport.html` | Report hasil test, buka lewat browser |
| `logs/automation.log` | Log dari setiap method dan test case |

Kedua file dibuat ulang setiap kali test dijalankan.

## Listener

| Class | Fungsi |
|---|---|
| `TestListener` | Mencatat status START, PASSED, FAILED, SKIPPED, dan ringkasan hasil ke log |
| `ReportListener` | Membuat Extent Report dan melampirkan screenshot saat test gagal |

Keduanya didaftarkan di `testng.xml`, jadi listener hanya aktif kalau test dijalankan lewat file itu atau lewat Gradle.

## Test case

| Test method | Jenis |
|---|---|
| `hardAssertLoginTest` | Hard Assert |
| `softAssertLoginTest` | Soft Assert |
| `dataDrivenLoginTest` | Data-Driven, 6 data dari `login-data.xlsx` |
