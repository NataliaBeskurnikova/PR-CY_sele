import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    final SelenideElement enterByPasswordBtn = $(".btn.btn-link.btn-block");
    final SelenideElement userInput = $("#email");
    final SelenideElement loginInput = $("[placeholder='Ваш пароль']");
    final SelenideElement submitBtn = $x("//*[text()='Войти']");

    @Step("Открываем страницу авторизации")
    public LoginPage openPage() {
        open("https://id.pr-cy.ru/signup/login/");

        return this;
    }

    @Step("Авторизуемся с валидными данными логина и пароля")
    public LoginPage login() {
        enterByPasswordBtn.click();
        userInput.setValue("bskurnikova@ya.ru");
        loginInput.setValue("188N70a56t");
        submitBtn.submit();

        return this;
    }
}
