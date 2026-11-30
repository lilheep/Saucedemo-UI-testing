package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseTest {

    @BeforeAll
    static void setUp() {

        Configuration.baseUrl = "https://www.saucedemo.com";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 6000;
        Configuration.headless = Boolean.getBoolean("headless") || System.getenv("CI") != null;

    }

    @BeforeEach
    void addAllureListener() {

        SelenideLogger.addListener("allure", new AllureSelenide());

    }

    @AfterEach
    void tearDown() {

        Selenide.closeWebDriver();

    }

}
