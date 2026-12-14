package qa.tests.web;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public final class InternetTest extends WebTestBase {
    @Test(description = "Фильтр находит раздел независимо от регистра и скрывает остальные")
    public void filterIgnoresCase() {
        home.filterBy("cHeCkBoXeS");
        assertEquals(home.matchingNames(), List.of("Checkboxes"));
    }

    @Test(description = "Пустая выдача объяснена, после очистки восстановлен весь каталог")
    public void clearingUnknownQueryRestoresCatalog() {
        int initialCount = home.matchCount();
        assertTrue(initialCount > 1, "На главной должен быть список примеров");
        home.filterBy("no-example-91qx");
        assertEquals(home.emptyMessage(), "No examples match.");
        assertEquals(home.matchCount(), 0);
        home.clearFilter();
        assertEquals(home.matchCount(), initialCount);
    }

    @Test(description = "Переход из каталога в Checkboxes и возврат по ссылке на главную")
    public void navigateToSectionAndBack() {
        var checkboxes = home.openCheckboxes();
        assertEquals(checkboxes.title(), "Checkboxes");
        assertEquals(checkboxes.path(), "/checkboxes");
        assertEquals(checkboxes.returnHome().heading(), "Welcome to the-internet");
    }

    @Test(description = "Оба флажка меняют состояние независимо друг от друга")
    public void checkboxesAreIndependent() {
        var page = home.openCheckboxes();
        assertFalse(page.firstChecked());
        assertTrue(page.secondChecked());
        page.toggleFirst();
        assertTrue(page.firstChecked());
        assertTrue(page.secondChecked(), "Второй флажок изменился при клике по первому");
        page.toggleSecond();
        assertTrue(page.firstChecked(), "Первый флажок изменился при клике по второму");
        assertFalse(page.secondChecked());
    }

    @DataProvider
    public Object[][] choices() {
        return new Object[][] {{"Option 1", "1"}, {"Option 2", "2"}};
    }

    @Test(dataProvider = "choices", description = "Выбранному тексту соответствует значение поля формы")
    public void chooseDropdownOption(String label, String value) {
        var dropdown = home.openDropdown();
        assertEquals(dropdown.selectedValue(), "", "Изначально значение не выбрано");
        dropdown.select(label);
        assertEquals(dropdown.selectedValue(), value);
    }

    @Test(description = "После двух добавлений каждое удаление убирает ровно одну кнопку")
    public void addAndRemoveElements() {
        var page = home.openElements();
        assertEquals(page.count(), 0);
        page.add();
        page.add();
        assertEquals(page.count(), 2);
        page.deleteOne();
        assertEquals(page.count(), 1);
        page.deleteOne();
        assertEquals(page.count(), 0);
    }

    @Test(description = "Ввод в JavaScript Prompt передаётся странице без изменений")
    public void submitPrompt() {
        var alerts = home.openAlerts();
        String text = "Привет, Selenium 42!";
        alerts.enterPrompt(text);
        assertEquals(alerts.result(), "You entered: " + text);
    }

    @Test(description = "Отмена диалога подтверждения отображается на странице")
    public void dismissConfirmation() {
        var alerts = home.openAlerts();
        alerts.cancelConfirmation();
        assertEquals(alerts.result(), "You clicked: Cancel");
    }

    @Test(description = "После асинхронного создания элемента выводится приветствие")
    public void waitForRenderedContent() {
        var page = home.openDynamicLoading();
        page.startRendering();
        assertEquals(page.loadedText(), "Hello World!");
    }
}
