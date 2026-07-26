import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.WebDriverRunner.*;

public class BaseTest {
    LoginPage loginPage;
    ProjectPage projectPage;

    @Step("Открытие браузера")
    @BeforeMethod
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
        Configuration.headless = false;

        Configuration.baseUrl = "https://pr-cy.ru/";
        Configuration.browserSize = "1600x900";
        Configuration.holdBrowserOpen = false;

        loginPage = new LoginPage();
        projectPage = new ProjectPage();
    }

    @Step("Закрытие браузера, очистка cookies")
    @AfterMethod
    public void close() {
        clearBrowserCache();
        Selenide.closeWebDriver();
    }
}
