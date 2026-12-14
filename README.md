# UI-тесты The Internet и Wikipedia для Android

Проект на Java с Selenium WebDriver, Appium и TestNG. В браузере проверяется публичный [каталог The Internet](https://the-internet.herokuapp.com/), на Android — официальное приложение Wikipedia. Учётная запись не нужна.

| Набор | Сценарии | Запуски с учётом данных | Команда в PowerShell |
| --- | ---: | ---: | --- |
| Веб | 9 | 10 | `.\mvnw.cmd test` |
| Android | 5 | 6 | `.\mvnw.cmd test -Pmobile` |
| Оба | 14 | 16 | `.\mvnw.cmd test -Pall` |

Команды выполняются из каталога с `pom.xml`. В Linux и macOS замените `.\mvnw.cmd` на `./mvnw`. С установленным Maven можно выполнить `mvn test`, `mvn test -Pmobile` или `mvn test -Pall` соответственно.

## Результаты проверки

14 декабря 2026 года на Windows 10 прошли все проверки в трёх веб-прогонах и двух прогонах на Android. В каждом мобильном прогоне TestNG выполнил шесть проверок без пропусков и повторных попыток. [Сводный отчёт](docs/reports/index.html) содержит время каждого сценария и ссылки на исходные отчёты TestNG. Для просмотра HTML откройте файл в браузере из распакованного проекта.

| Окружение | JDK | Прошли | Ошибки / пропуски | Время набора | Отчёт |
| --- | --- | ---: | ---: | ---: | --- |
| Android 14 · первый запуск | Corretto 21.0.5 | 6/6 | 0 / 0 | 68,68 с | [TestNG](docs/reports/android-14.html) |
| Android 14 · холодный перезапуск | Corretto 21.0.5 | 6/6 | 0 / 0 | 63,14 с | [TestNG](docs/reports/android-14-repeat.html) |
| Chrome 159.0.8154.58 | Corretto 21.0.5 | 10/10 | 0 / 0 | 93,18 с | [TestNG](docs/reports/chrome-jdk21.html) |
| Edge 159.0.4402.55 | Corretto 21.0.5 | 10/10 | 0 / 0 | 78,38 с | [TestNG](docs/reports/edge-jdk21.html) |
| Chrome 159.0.8154.58 | Oracle 25.0.1 | 10/10 | 0 / 0 | 76,12 с | [TestNG](docs/reports/chrome-jdk25.html) |

**Проверенное устройство.** Эмулятор Pixel 6, Android 14 (API 34, AOSP x86_64), 1080 × 2400, English (United States). Использованы Android Emulator 37.3.10, Platform-Tools 37.0.3, Build-Tools 35.0.0, Wikipedia 2.7.50524, Appium 4.1.0 и UiAutomator2 10.8.6. Для второго прогона эмулятор загружен заново без снимка состояния и перезапущен Appium. Длительности взяты из TestNG и включают создание и завершение сессий. Время загрузки эмулятора в них не входит.

## Быстрый запуск в браузере

Установите JDK 17 или новее, рекомендуется JDK 21, и Chrome или Edge. Укажите каталог JDK в `JAVA_HOME`. Maven Wrapper загрузит Maven 3.9.14. При первом запуске нужен доступ к Maven Central и хранилищу драйверов браузера. Версию драйвера подбирает встроенный [Selenium Manager](https://www.selenium.dev/documentation/selenium_manager/).

```powershell
.\mvnw.cmd -v
.\mvnw.cmd test
```

Следующая команда запускает Edge с видимым окном и ожиданием до 25 секунд.

```powershell
.\mvnw.cmd test "-Dweb.browser=edge" "-Dweb.headless=false" "-Dweb.timeout=25"
```

У каждого теста свой экземпляр браузера. Веб-набор запускается без Appium, Node.js и Android SDK.

## Запуск Wikipedia

> **Используйте отдельный тестовый эмулятор или тестовый телефон.** Перед каждым методом Appium останавливает Wikipedia и очищает её локальные данные, включая историю, настройки и сохранённые материалы. Включено автоматическое предоставление запрошенных приложением разрешений. По умолчанию выбран `emulator-5554`.

### 1. Подготовьте окружение

1. Установите JDK и [Node.js](https://nodejs.org/) 24.15 или новее в ветке 24 с npm 10+. Проект использует локальные версии Appium 4.1.0 и UiAutomator2 10.8.6 из `package-lock.json`.
2. В [SDK Manager](https://developer.android.com/studio/intro/update#sdk-manager) Android Studio установите Android SDK Platform 34, Platform-Tools, Build-Tools 35.0.0, Command-line Tools и Android Emulator. Проверьте путь к SDK. Для Windows с типовым расположением задайте переменные перед запуском Appium и команд `adb`.

```powershell
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
$env:Path = "$env:JAVA_HOME\bin;$env:ANDROID_HOME\platform-tools;$env:ANDROID_HOME\emulator;$env:Path"
node -v
npm -v
adb version
```

3. Через [Device Manager](https://developer.android.com/studio/run/managing-avds) создайте Pixel 6 с Android 14 (API 34, x86_64 на Intel/AMD). Дождитесь загрузки, разблокируйте экран, оставьте только **English (United States)** и проверьте, что устройство открывает `en.wikipedia.org`. На тестовом телефоне включите отладку по USB и разрешите подключение компьютера.
4. Выполните `adb devices`. Скопируйте серийный номер со статусом `device`. Если он отличается от `emulator-5554`, подставьте его и в установку APK, и в запуск тестов.

Для повторения холодного старта в Windows можно запустить ранее созданный AVD по имени. При проверке использовалось имя `Wikipedia_API34`. Оставьте этот терминал открытым, дождитесь загрузки Android и продолжите в терминале с теми же переменными SDK.

```powershell
emulator -list-avds
emulator -avd Wikipedia_API34 -port 5554 -no-window -no-snapshot -no-boot-anim -no-audio -gpu software -cores 4 -memory 3072
```

На выделенном эмуляторе при проверке отключены анимации. Для воспроизведения этих настроек выполните следующие команды после загрузки.

```powershell
adb -s emulator-5554 shell settings put global window_animation_scale 0
adb -s emulator-5554 shell settings put global transition_animation_scale 0
adb -s emulator-5554 shell settings put global animator_duration_scale 0
```

### 2. Установите Appium и APK

```powershell
npm ci
npm run drivers
npm run doctor
npm run wiki:download
adb -s emulator-5554 install -r target/wikipedia.apk
adb -s emulator-5554 shell pm path org.wikipedia
```

Команда `npm run drivers` должна показать `uiautomator2@10.8.6`. Для локальной установки запускайте команды из корня проекта с незаданной переменной `APPIUM_HOME`. Исправьте обязательные ошибки из `npm run doctor`. FFmpeg и GStreamer для этих сценариев не нужны.

Скрипт загружает [Wikipedia 2.7.50524 от Wikimedia](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50524-r-2025-03-04.apk) и проверяет SHA-256. Если сервер ограничил загрузку, сохраните этот APK как `target/wikipedia.apk` и повторите `npm run wiki:download` для проверки. [Ресурсы этого выпуска](https://github.com/wikimedia/apps-android-wikipedia/tree/7730f3916a7d95c1f5fd9050a878e08457e942ab/app/src/main) использованы для подбора локаторов. На другой версии подписи и структура экранов могут отличаться.

### 3. Запустите сервер и тесты

В первом терминале запустите сервер и оставьте его работающим.

```powershell
npm run appium
```

Во втором терминале проверьте готовность сервера и запустите набор.

```powershell
(Invoke-RestMethod http://127.0.0.1:4723/status).value.ready
.\mvnw.cmd test -Pmobile "-Dandroid.udid=emulator-5554"
```

Для общего прогона выполните `.\mvnw.cmd test -Pall` с тем же параметром устройства. После завершения остановите сервер сочетанием Ctrl+C. Фоновый эмулятор можно закрыть командой `adb -s emulator-5554 emu kill`. В IDE можно открыть проект как Maven и запустить нужный XML из [suites](src/test/resources/suites).

## Сценарии и ожидаемые результаты

В [InternetTest](src/test/java/qa/tests/web/InternetTest.java) тестируются следующие действия.

| Действие | Ожидаемый результат |
| --- | --- |
| Ввести `cHeCkBoXeS` в фильтр | Остаётся только ссылка Checkboxes |
| Ввести отсутствующий запрос и очистить поле | Сначала видна надпись `No examples match.`, затем восстановлено исходное число разделов |
| Открыть Checkboxes и вернуться по ссылке Home | Заголовок и путь совпадают с разделом, после возврата виден заголовок главной |
| По очереди переключить два флажка | Каждый клик меняет только выбранный флажок |
| Выбрать Option 1 или Option 2 | Значение поля равно `1` или `2`. Оба набора передаются через DataProvider |
| Дважды добавить и по одной удалить кнопки | Число кнопок меняется с 0 до 2, затем до 1 и 0 |
| Отправить кириллицу в JavaScript Prompt | Страница выводит введённую строку без изменений |
| Отменить JavaScript Confirm | Страница показывает `You clicked: Cancel` |
| Запустить второй пример Dynamic Loading | Элемент с текстом `Hello World!` появляется, индикатор исчезает |

В [WikipediaTest](src/test/java/qa/tests/mobile/WikipediaTest.java) каждый сценарий начинается с новой сессии. Если приложение показывает знакомство, тест нажимает Skip.

| Действие | Ожидаемый результат |
| --- | --- |
| Открыть ленту | Доступны строка поиска и вкладка Search |
| Перейти на вкладку Search до чтения статей | Видна надпись `No recently viewed articles` |
| Ввести `earth` или `saturn` | Поле содержит запрос, среди результатов есть точный заголовок Earth или Saturn |
| Очистить загруженную выдачу Saturn | Кнопка очистки и результаты исчезают, возвращается подсказка пустого поиска |
| Открыть точный результат Earth | Экран статьи загружен, в WebView прочитан заголовок Earth |

## Параметры и структура

Значения из [config.properties](src/test/resources/config.properties) переопределяются через `"-Dключ=значение"`. Таймауты указаны в секундах.

| Параметр | По умолчанию | Назначение |
| --- | --- | --- |
| `web.url` | `https://the-internet.herokuapp.com/` | Главная страница сайта |
| `web.browser` | `chrome` | `chrome` или `edge` |
| `web.headless` | `true` | Фоновый режим браузера |
| `web.timeout` | `15` | Ожидание элемента веб-страницы |
| `appium.url` | `http://127.0.0.1:4723` | Адрес Appium без `/wd/hub` |
| `android.udid` | `emulator-5554` | Серийный номер из `adb devices` |
| `android.deviceName` | `Android Emulator` | Имя устройства в параметрах сессии |
| `android.appPackage` | `org.wikipedia` | Пакет приложения |
| `android.appActivity` | `.main.MainActivity` | Стартовая Activity |
| `android.timeout` | `30` | Ожидание элемента Android |

[Зависимости Maven](pom.xml) включают Selenium 4.50.0, Appium Java Client 11.1.0 и TestNG 7.11.0. Selenium BOM фиксирует совместимые версии библиотек [по таблице Appium Java Client](https://github.com/appium/java-client/blob/master/docs/compatibility.md).

- `src/test/java/qa/config` читает настройки, `drivers` создаёт браузер и Android-сессию.
- `pages/web` и `pages/mobile` содержат локаторы, пользовательские действия и явные ожидания WebDriverWait.
- `tests/web` и `tests/mobile` содержат проверки, наборы данных и управление сессиями через `@BeforeMethod` и `@AfterMethod`.
- `src/test/resources/suites` содержит `web.xml`, `mobile.xml` и общий `all.xml`.

## Отчёты и диагностика

После каждого прогона откройте `target/surefire-reports/index.html`. Для пересылки подходит автономный `emailable-report.html`. В `testng-results.xml` записаны параметры, длительности и статусы. При падении тестового метода с активным драйвером снимок экрана сохраняется в `target/screenshots/`. Следующий запуск может перезаписать отчёт, поэтому сохраняйте нужные результаты отдельно.

| Симптом | Что проверить |
| --- | --- |
| Запускается старая Java | Сверьте `.\mvnw.cmd -v` и `JAVA_HOME` |
| Selenium пишет о несовпадении CDP | В этом наборе используется стандартный WebDriver. В зафиксированных прогонах с браузерами 159 предупреждение не повлияло на проверки |
| Appium не обнаружил Android SDK | Проверьте `ANDROID_HOME` в терминале сервера и перезапустите его после изменения переменных |
| Устройство отображается как `unauthorized` | Разблокируйте устройство и подтвердите отладку по USB |
| Поиск пуст или таймаут при открытии статьи | Проверьте доступ к английской Wikipedia на устройстве, версию APK, язык и снимок экрана |

## GitHub Actions

[Конфигурация CI](.github/workflows/ui.yml) запускает Chrome при push и pull request. Для Android выберите **Actions → UI tests → Run workflow**, отметьте запуск Wikipedia и запустите задачу. Она создаст временный эмулятор API 34, установит проверенный APK, поднимет Appium и выполнит профиль `mobile`. Отчёты и снимки доступны в артефактах `web` и `wikipedia` в течение семи дней. Облачный прогон в приведённую выше статистику не входит.
