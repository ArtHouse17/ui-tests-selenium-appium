# Автотесты The Internet и Wikipedia

Тесты написаны на Java и запускаются через TestNG. Нужны JDK 17 или новее и доступ в интернет. Укажите путь к JDK в `JAVA_HOME` и откройте PowerShell в папке с [pom.xml](pom.xml). Maven скачается при первом запуске.

## Тесты сайта

На сайте [The Internet](https://the-internet.herokuapp.com/) тесты Selenium проверяют фильтр, переходы по ссылкам, формы и диалоговые окна. Например, если по запросу ничего не нашлось, после очистки поля должен снова появиться весь список.

По умолчанию тесты запускаются в Chrome.

```powershell
.\mvnw.cmd test
```

Для Edge добавьте к команде `"-Dweb.browser=edge"`. Остальные настройки есть в [config.properties](src/test/resources/config.properties).

## Wikipedia на Android

Тесты охватывают главный экран, историю просмотров и поиск статей Earth и Saturn. После очистки строки поиска результаты должны исчезнуть. При открытии статьи Earth тест сверяет её заголовок с названием в поиске.

1. Установите Node.js 24.15 с npm 10 или новее. В Android Studio откройте [SDK Manager](https://developer.android.com/studio/intro/update#sdk-manager) и установите Android SDK Platform 34, Platform-Tools, Build-Tools и Android Emulator.
2. Укажите путь к SDK в `ANDROID_HOME` и добавьте папку `platform-tools` в `Path`.
3. В [Device Manager](https://developer.android.com/studio/run/managing-avds) запустите отдельный эмулятор с Android 14. Выберите English (United States) единственным языком системы. Appium очищает данные Wikipedia перед каждым тестом и автоматически выдаёт приложению разрешения.
4. Проверьте номер эмулятора командой `adb devices`. Если он отличается от `emulator-5554`, подставьте свой номер в команды установки APK и запуска тестов.

В первом терминале установите Appium с драйвером UiAutomator2 и [Wikipedia 2.7.50524](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50524-r-2025-03-04.apk). Последняя команда запускает сервер Appium.

```powershell
npm ci
npm run wiki:download
adb -s emulator-5554 install -r target/wikipedia.apk
npm run appium
```

Оставьте сервер запущенным и откройте второй терминал в папке проекта.

```powershell
.\mvnw.cmd test -Pmobile "-Dandroid.udid=emulator-5554"
```

Чтобы запустить оба набора, замените `-Pmobile` на `-Pall`.

## Результаты

Все 10 веб-проверок прошли в Chrome и Edge. На эмуляторе Pixel 6 с Android 14 прошли 6 из 6 проверок. После перезапуска эмулятора и Appium результат повторился.

[Сводный отчёт](docs/reports/index.html) можно открыть в браузере после скачивания проекта. После каждого запуска TestNG сохраняет новый отчёт в `target/surefire-reports/index.html`.
