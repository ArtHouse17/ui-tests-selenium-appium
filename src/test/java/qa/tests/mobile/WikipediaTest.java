package qa.tests.mobile;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public final class WikipediaTest extends MobileTestBase {
    @Test(description = "После пропуска знакомства доступны поиск в ленте и вкладка Search")
    public void homeShowsSearchControls() {
        assertTrue(explore.searchAvailable(), "Строка поиска недоступна");
        assertTrue(explore.searchTabAvailable(), "Вкладка Search недоступна");
    }

    @Test(description = "На чистой установке вкладка Search показывает пустую историю")
    public void freshHistoryIsEmpty() {
        assertEquals(explore.openEmptyHistory(), "No recently viewed articles");
    }

    @DataProvider
    public Object[][] planets() {
        return new Object[][] {{"earth", "Earth"}, {"saturn", "Saturn"}};
    }

    @Test(dataProvider = "planets", description = "Поиск без учёта регистра находит статью с точным названием")
    public void searchReturnsPlanet(String query, String expectedTitle) {
        var search = explore.openSearch().searchFor(query);
        assertEquals(search.query(), query);
        var titles = search.resultTitles();
        assertTrue(titles.contains(expectedTitle), "Ожидали «" + expectedTitle + "», получили " + titles);
    }

    @Test(description = "Очистка запроса скрывает результаты и возвращает подсказку поиска")
    public void clearSearchResults() {
        var search = explore.openSearch().searchFor("Saturn");
        assertTrue(search.resultTitles().contains("Saturn"), "Исходная выдача не загружена");
        search.clear();
        assertFalse(search.hasResults(), "После очистки остались результаты");
        assertEquals(search.emptyMessage(), "Search Wikipedia in more languages");
    }

    @Test(description = "Точное совпадение Earth открывает статью с тем же заголовком")
    public void openEarthArticle() {
        var article = explore.openSearch().searchFor("Earth").openResult("Earth");
        assertEquals(article.title(), "Earth");
    }
}
