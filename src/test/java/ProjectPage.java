import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class ProjectPage {
    final SelenideElement toolsTab = $x("//*[text()='Инструменты']");
}
