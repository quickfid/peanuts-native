package dev.peanuts.ui;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Russian UI localization layer for Peanuts Native.
 * Translates visible UI labels at presentation time without mutating upstream internal keys
 * (SettingsSections, GameAreas, SharedPreferences, env switches), preserving 100% compatibility.
 */
public final class Ru {
    private Ru() {}

    private static final Map<String, String> M = new HashMap<>(1024);
    private static final WeakHashMap<TextView, CharSequence> LAST_TEXT = new WeakHashMap<>();
    private static final WeakHashMap<TextView, CharSequence> ORIG_TEXT = new WeakHashMap<>();
    private static final WeakHashMap<TextView, CharSequence> LAST_HINT = new WeakHashMap<>();
    private static final WeakHashMap<View, Boolean> ATTACHED = new WeakHashMap<>();

    private static final Pattern P_SET = Pattern.compile("^(\\d+) set$");
    private static final Pattern P_GAMES = Pattern.compile("^(\\d+) games?$");
    private static final Pattern P_PLAYED_DAYS = Pattern.compile("^Played (\\d+) days ago$");
    private static final Pattern P_DOWN_TO = Pattern.compile("^Down to (.+)$");
    private static final Pattern P_HELD_AT = Pattern.compile("^Held at (.+)$");
    private static final Pattern P_GAME_RATE = Pattern.compile("^Game, (.+)$");
    private static final Pattern P_GAME_OWN = Pattern.compile("^Game['’]s own \\((.+)\\)$");
    private static final Pattern P_UP_TO = Pattern.compile("^Up to (\\d+)$");
    private static final Pattern P_SECONDS = Pattern.compile("^(\\d+) seconds?$");
    private static final Pattern P_TRY_IF = Pattern.compile("^Try this if (.+)$");
    private static final Pattern P_FOR_EVERY = Pattern.compile("^(.+), for every game$");
    private static final Pattern P_DISPLAY_COLON = Pattern.compile("^Display: (.+)$");
    private static final Pattern P_SWITCH_TO = Pattern.compile("^Switch to (.+)$");
    private static final Pattern P_REMOVE_X = Pattern.compile("^Remove (.+)$");
    private static final Pattern P_SEARCH_X = Pattern.compile("^Search (.+)$");
    private static final Pattern P_TODAY = Pattern.compile("^Today (.+)$");
    private static final Pattern P_YESTERDAY = Pattern.compile("^Yesterday (.+)$");
    private static final Pattern P_PLAYED_ON = Pattern.compile("^Played on (.+)$");
    private static final Pattern P_YOU_PLAYED = Pattern.compile("^You played (.+)$");
    private static final Pattern P_N_OF_M = Pattern.compile("^(\\d+) of (\\d+)(.*)$");
    private static final Pattern P_SUFFIX_DEF = Pattern.compile("^(.+) \\((default|yours|auto)\\)$");
    private static final Pattern P_SWITCHES = Pattern.compile("^(\\d+) switch(?:es)? (on|set)(.*)$");
    private static final Pattern P_ALL_ADV = Pattern.compile("^All (\\d+) in Advanced$");
    private static final Pattern P_DEFAULT_PAR = Pattern.compile("^Default \\((.+)\\)$");
    private static final Pattern P_GAME_DEF_PAR = Pattern.compile("^Game default \\((.+)\\)$");
    private static final Pattern P_GAME_DEF_DOT = Pattern.compile("^Game default · (.+)$");
    private static final Pattern P_RECOMMENDED_COLON = Pattern.compile("^Recommended: (.+)$");
    private static final Pattern P_AUTO_COLON = Pattern.compile("^Auto: (.+)$");
    private static final Pattern P_LINES_COLON = Pattern.compile("^(\\d+) lines?: (.+)$");
    private static final Pattern P_ADV_AREA = Pattern.compile("^([▸▾]) (.+) \\((\\d+)\\)$");
    private static final Pattern P_SHOW_N = Pattern.compile("^Show (\\d+)$");
    private static final Pattern P_VERSION_X = Pattern.compile("^Version (.+)$");
    private static final Pattern P_NEW_IN = Pattern.compile("^New in (.+)$");
    private static final Pattern P_PEANUTS_CRACKED = Pattern.compile("^([0-9,]+) peanuts? cracked$");
    private static final Pattern P_PEANUTS_CRACKED_COLON = Pattern.compile("^Peanuts cracked: (.+)$");
    private static final Pattern P_RESET_FOR = Pattern.compile("^Reset to defaults · (.+)$");
    private static final Pattern P_USE_REC_FOR = Pattern.compile("^Use recommended · (.+)$");
    private static final Pattern P_EXTRA_ENV_FOR = Pattern.compile("^Extra environment · (.+)$");
    private static final Pattern P_LOOKING_IN = Pattern.compile("^Looking in (\\d+) folders…$");
    private static final Pattern P_DONE_COLON = Pattern.compile("^Done: (.+)$");
    private static final Pattern P_PREREL_COMMA = Pattern.compile("^Pre-release, (.+)$");
    private static final Pattern P_TURNED_ON_BY = Pattern.compile("^Turned on by (.+)$");

    private static void p(String en, String ru) { M.put(en, ru); }

    static {
        // ---- Common buttons & actions ----
        p("Play", "Играть");
        p("Pause", "Пауза");
        p("Resume", "Продолжить");
        p("Stop", "Остановить");
        p("Prepare", "Подготовить");
        p("Preparing", "Подготовка");
        p("Prepare again", "Подготовить заново");
        p("Continue preparing", "Продолжить подготовку");
        p("Play anyway", "Всё равно играть");
        p("Settings", "Настройки");
        p("Back", "Назад");
        p("Close", "Закрыть");
        p("Cancel", "Отмена");
        p("Save", "Сохранить");
        p("OK", "ОК");
        p("Done", "Готово");
        p("Apply", "Применить");
        p("Reset", "Сбросить");
        p("Reset to defaults", "Сбросить по умолчанию");
        p("Clear", "Очистить");
        p("Delete", "Удалить");
        p("Remove", "Удалить");
        p("Add", "Добавить");
        p("Install", "Установить");
        p("Uninstall", "Удалить");
        p("Update", "Обновить");
        p("Update all", "Обновить все");
        p("Download", "Скачать");
        p("Downloading", "Скачивание");
        p("Import", "Импорт");
        p("Import a file", "Импорт файла");
        p("Export", "Экспорт");
        p("Share", "Поделиться");
        p("Share text", "Поделиться текстом");
        p("Send", "Отправить");
        p("Copy", "Копировать");
        p("Details", "Подробнее");
        p("Hide details", "Скрыть подробности");
        p("Show details", "Показать подробности");
        p("Copy details", "Копировать подробности");
        p("Details copied", "Подробности скопированы");
        p("Search", "Поиск");
        p("More", "Ещё");
        p("Continue", "Продолжить");
        p("Skip", "Пропустить");
        p("Next", "Далее");
        p("Retry", "Повторить");
        p("Confirm", "Подтвердить");
        p("Yes", "Да");
        p("No", "Нет");
        p("Hide", "Скрыть");
        p("Show", "Показать");
        p("Set", "Задать");
        p("Edit", "Изменить");
        p("Rename", "Переименовать");
        p("Restart", "Перезапустить");
        p("Working", "Выполняется");
        p("Checking", "Проверка");
        p("Checking…", "Проверка…");
        p("Check now", "Проверить сейчас");
        p("All off", "Выкл. всё");
        p("Select all", "Выбрать всё");
        p("Enable", "Включить");
        p("Disable", "Отключить");
        p("Change", "Изменить");
        p("Choose", "Выбрать");
        p("Manage", "Управление");
        p("Open", "Открыть");

        // ---- Common values & states ----
        p("On", "Вкл");
        p("Off", "Выкл");
        p("Auto", "Авто");
        p("Default", "По умолчанию");
        p("System", "Системный");
        p("Custom", "Свой");
        p("Recommended", "Рекомендуется");
        p("Recommended for this phone", "Рекомендуется для этого устройства");
        p("Use recommended", "Использовать рекомендуемые");
        p("Changed", "Изменено");
        p("Experimental", "Экспериментально");
        p("Dev", "Разраб.");
        p("Optional", "Необязательно");
        p("Ready", "Готово");
        p("Not set", "Не задано");
        p("Not linked", "Не привязано");
        p("Not read", "Не прочитано");
        p("Not played", "Не запускалась");
        p("Not backed up", "Нет резервной копии");
        p("None", "Нет");
        p("Never", "Никогда");
        p("Always", "Всегда");
        p("All", "Все");
        p("Both", "Оба");
        p("Docked", "Док-станция");
        p("Handheld", "Портативный");
        p("Landscape", "Альбомная");
        p("Portrait", "Портретная");
        p("Fit", "Вписать");
        p("Stretch", "Растянуть");
        p("Fill", "Заполнить");
        p("Center", "По центру");
        p("Centre", "По центру");
        p("Top center", "Сверху по центру");
        p("Top left", "Сверху слева");
        p("Top right", "Сверху справа");
        p("Bottom left", "Снизу слева");
        p("Bottom center", "Снизу по центру");
        p("Bottom right", "Снизу справа");
        p("Left", "Слева");
        p("Right", "Справа");
        p("Up", "Вверх");
        p("Down", "Вниз");
        p("Closer", "Ближе");
        p("Wider", "Шире");
        p("Normal", "Обычный");
        p("Small", "Малый");
        p("Large", "Большой");
        p("Simple", "Простой");
        p("Full", "Полный");
        p("Classic", "Классическая");
        p("Reduced", "Уменьшенные");
        p("Fixed", "Фиксированный");
        p("Each game's own", "Как в каждой игре");
        p("Phone's language", "Язык телефона");
        p("The phone's clock", "Часы телефона");
        p("Stats", "Статистика");
        p("Cover", "Обложка");
        p("Just now", "Только что");
        p("Just started", "Только запущена");
        p("From the next start", "Со следующего запуска");
        p("These apply at the next start.", "Применяется со следующего запуска.");
        p("For testing and troubleshooting.", "Для тестирования и диагностики.");
        p("For this game only. Default follows Settings.", "Только для этой игры. «По умолчанию» берёт значение из Настроек.");
        p("For every game. A game's own settings come first.", "Для всех игр. Настройки конкретной игры имеют приоритет.");
        p("A game's own settings (tap its tile) override these.", "Настройки конкретной игры (нажмите на её карточку) имеют приоритет.");
        p("Up to four", "До четырёх");
        p("3 seconds", "3 секунды");
        p("Fixed, 2x", "Фиксированный, 2x");
        p("Phone 1080p", "Телефон 1080p");
        p("Home, or hold − and +", "Home или удержание − и +");
        p("Off, on a handheld with its own controls On", "Выкл (на консолях со встроенными кнопками — Вкл)");
        p("Player", "Игрок");
        p("Beta", "Бета");
        p("What's new", "Что нового");

        // ---- Home / Library / Sort / Views ----
        p("Home", "Главная");
        p("Your games", "Ваши игры");
        p("My games", "Мои игры");
        p("All games", "Все игры");
        p("Add game", "Добавить игру");
        p("Add your game", "Добавьте свою игру");
        p("Add game: your dump is…", "Добавить игру: источник…");
        p("No game added", "Игры не добавлены");
        p("A game's name", "Название игры");
        p("Search for a game", "Поиск игры");
        p("Search every setting", "Поиск по всем настройкам");
        p("Name, short name or title ID", "Название или Title ID");
        p("Grid", "Сетка");
        p("Row", "Список");
        p("Compact", "Компактно");
        p("Carousel", "Карусель");
        p("Covers", "Обложки");
        p("Last played", "Недавние");
        p("Name A–Z", "По имени А–Я");
        p("Recently added", "Недавно добавленные");
        p("Play time", "Время игры");
        p("Most recent first", "Сначала недавние");
        p("Newest in the library first", "Сначала новые в библиотеке");
        p("Most hours first", "Сначала самые долгие");
        p("Played today", "Играли сегодня");
        p("Played yesterday", "Играли вчера");

        // ---- Settings sections (SettingsSections.java) ----
        p("Library", "Библиотека");
        p("Console", "Консоль");
        p("Graphics", "Графика");
        p("Controls", "Управление");
        p("Screens", "Экраны");
        p("Users", "Пользователи");
        p("App", "Приложение");
        p("Help", "Справка");
        p("Developer", "Разработчику");
        p("About", "О приложении");

        // Section descriptions & summaries
        p("Where the app finds your games, the space they take and the time you played.", "Где приложение ищет игры, сколько места они занимают и время игры.");
        p("What games find on a console of their own: its keys, its firmware, its language and its clock.", "Ключи, прошивка, язык и часы виртуальной консоли.");
        p("What each screen shows, where the companion goes, and when the screen stays on.", "Настройка экранов, компаньона, ТВ и режима подсветки.");
        p("Who plays, and the Miis and amiibo games can use.", "Профили игроков, Mii и виртуальные amiibo.");
        p("How the app looks and feels, its pop-ups, its in-game panel, and its updates.", "Внешний вид, уведомления, панель в игре и обновления.");
        p("Checks for this device, the log, and answers to common questions.", "Проверки устройства, логи и ответы на вопросы.");
        p("For testing and for adb. Leave these as they are unless you were asked to change one.", "Инструменты для тестирования и ADB. Меняйте только при необходимости.");
        p("The app, the games in it and the people who made it.", "О приложении, поддерживаемых играх и авторах.");

        p("Game, update and DLC folders, builds, space and play time", "Папки игр, обновлений и DLC, сборки, память и время игры");
        p("Keys, firmware, language and the clock", "Ключи, прошивка, язык и часы");
        p("GPU driver, picture and speed", "Драйвер GPU, изображение и скорость");
        p("Buttons, touch controls and the controller", "Кнопки, сенсорное управление и геймпад");
        p("Both screens, the companion, a TV, rotation, keeping the screen on", "Два экрана, компаньон, ТВ, поворот и подсветка");
        p("The companion beside the game, a TV, rotation, keeping the screen on", "Компаньон рядом с игрой, ТВ, поворот и подсветка");
        p("Users, Miis and amiibo", "Пользователи, Mii и amiibo");
        p("Home view, theme, haptics, motion, sounds, pop-ups, the in-game panel, updates, Smooth Experience and other apps' sound", "Вид главного экрана, тема, вибрация, анимации, звуки, уведомления и обновления");
        p("Readiness check, self-test, log and answers", "Проверка готовности, самотест, логи и ответы");
        p("Advanced, tester settings, adb and Developer view", "Расширенные параметры, ADB и режим разработчика");
        p("The app, its games, credits, licenses and Peanuts cracked", "О приложении, играх, авторах и лицензиях");

        // Settings groups
        p("Folders", "Папки");
        p("Builds", "Сборки");
        p("PC", "ПК");
        p("Space", "Память");
        p("Keys and firmware", "Ключи и прошивка");
        p("Language", "Язык");
        p("Clock", "Часы");
        p("Driver", "Драйвер");
        p("Picture", "Изображение");
        p("Speed", "Скорость");
        p("Controllers", "Геймпады");
        p("Touch", "Сенсорное управление");
        p("In game", "В игре");
        p("Second screen", "Второй экран");
        p("Companion", "Компаньон");
        p("TV", "ТВ");
        p("Display", "Экран");
        p("Miis", "Mii");
        p("For your games", "Для ваших игр");
        p("Look", "Внешний вид");
        p("Feel", "Отклик");
        p("Pop-ups", "Уведомления");
        p("In-game panel", "Панель в игре");
        p("Updates", "Обновления");
        p("Extras", "Дополнительно");
        p("Checks", "Проверки");
        p("Questions and logs", "Вопросы и логи");
        p("Account", "Аккаунт");
        p("Testing", "Тестирование");

        // Settings rows
        p("Game folder", "Папка с играми");
        p("Update and DLC folder", "Папка обновлений и DLC");
        p("Build folder", "Папка сборок");
        p("Saves folder", "Папка сохранений");
        p("Frontend pictures", "Обложки фронтенда");
        p("Frontend folder", "Папка фронтенда");
        p("Add folder", "Добавить папку");
        p("Rescan", "Пересканировать");
        p("Only while charging", "Только на зарядке");
        p("Overnight", "Только ночью");
        p("Ignore PCs", "Игнорировать ПК");
        p("Load NSP / XCI directly", "Запускать NSP / XCI напрямую");
        p("Free up space", "Освободить место");
        p("Storage", "Хранилище");
        p("Played", "Время игры");
        p("Keys", "Ключи");
        p("Firmware", "Прошивка");
        p("Console language", "Язык консоли");
        p("Time of day", "Время суток");
        p("GPU driver", "Драйвер GPU");
        p("Choose driver", "Выбрать драйвер");
        p("Change driver", "Сменить драйвер");
        p("Console mode", "Режим консоли");
        p("Resolution", "Разрешение");
        p("Game resolution", "Разрешение игры");
        p("Resolution scale", "Масштаб разрешения");
        p("Upscaler", "Апскейлер");
        p("FSR sharpness", "Резкость FSR");
        p("Sharpness", "Резкость");
        p("Temporal sharpness", "Временная резкость");
        p("Motion clarity", "Чёткость в движении");
        p("CRT filter", "CRT-фильтр");
        p("CRT filter on the bottom screen", "CRT-фильтр на нижнем экране");
        p("Dynamic resolution", "Динамическое разрешение");
        p("Frame rate cap", "Ограничение FPS");
        p("Frame rate", "Частота кадров");
        p("Limit", "Лимит");
        p("Frame generation", "Генерация кадров");
        p("Frame generation options", "Параметры генерации кадров");
        p("Use fast cores", "Использовать быстрые ядра");
        p("Learn shaders while playing", "Обучение шейдеров во время игры");
        p("Overlay", "Оверлей");
        p("On-screen controller", "Экранный геймпад");
        p("On-screen controls", "Экранные кнопки");
        p("Controller: in-game panel", "Геймпад: панель в игре");
        p("Quick menu button", "Кнопка быстрого меню");
        p("Bottom screen", "Нижний экран");
        p("Games without a companion", "Игры без компаньона");
        p("Swap screens", "Поменять экраны местами");
        p("Match main screen brightness", "Яркость как на основном экране");
        p("Companions", "Компаньоны");
        p("Companion beside the game", "Компаньон рядом с игрой");
        p("Companion on a TV", "Компаньон на ТВ");
        p("TV and monitors", "ТВ и мониторы");
        p("Screen rotation", "Поворот экрана");
        p("Arrange screens", "Расположение экранов");
        p("Keep the screen on while preparing", "Не выключать экран при подготовке");
        p("amiibo pictures", "Картинки amiibo");
        p("Home view", "Вид главного экрана");
        p("Theme", "Тема");
        p("Haptics", "Виброотклик");
        p("Motion", "Анимации");
        p("Sounds", "Звуки");
        p("Place in games", "Позиция в играх");
        p("Pop-up time", "Время показа");
        p("Pop-up size", "Размер уведомлений");
        p("Pop-ups at once", "Уведомлений одновременно");
        p("Pop-up sound", "Звук уведомлений");
        p("Mods tab", "Вкладка модов");
        p("App update", "Обновление приложения");
        p("Check for updates", "Проверить обновления");
        p("Changelog", "Список изменений");
        p("Beta updates", "Бета-обновления");
        p("Build kits", "Комплекты сборки");
        p("Signed build kits", "Подписанные комплекты сборки");
        p("Signed kit", "Подписанный комплект");
        p("Update kit", "Обновить комплект");
        p("Mod kits", "Комплекты модов");
        p("Smooth Experience", "Плавный режим");
        p("Start screen", "Экран запуска");
        p("Preparing graphics notice", "Уведомление о подготовке графики");
        p("Graphics driver notice", "Уведомление драйвера GPU");
        p("Play with other apps' sound", "Не глушить звук других приложений");
        p("Readiness check", "Проверка готовности");
        p("Graphics self-test", "Самотест графики");
        p("Questions and answers", "Вопросы и ответы");
        p("Share log", "Поделиться логом");
        p("Share log…", "Поделиться логом…");
        p("Share build log", "Поделиться логом сборки");
        p("Send log", "Отправить лог");
        p("My reports", "Мои отчёты");
        p("Report updates", "Уведомления об отчётах");
        p("Advanced", "Расширенные");
        p("Tester settings", "Настройки тестировщика");
        p("ADB control (debug)", "Управление по ADB (отладка)");
        p("Developer view", "Режим разработчика");

        // ---- GamePage areas & rows (GameAreas.java & GameHelp.java) ----
        p("Mods & Cheats", "Моды и читы");
        p("Saves", "Сохранения");
        p("Game options", "Параметры игры");
        p("Build", "Сборка");
        p("Files", "Файлы");
        p("Pack", "Пакет");
        p("On this device", "На этом устройстве");
        p("Game files", "Файлы игры");
        p("How the game is drawn and how fast it runs. What is not set here follows Settings.", "Настройки графики и скорости для этой игры. Незаданные берутся из Настроек.");
        p("Cheats and mods you added from this device. A cheat works at once in the game, a mod from its next start.", "Читы и моды с устройства. Читы работают сразу, моды — со следующего запуска.");
        p("The game's saves: back one up, bring one back, or give it to another user.", "Сохранения игры: резервная копия, восстановление или перенос другому пользователю.");
        p("The game's own switches and its language. Most apply from the next start.", "Внутренние опции игры и её язык. Большинство применяется со следующего запуска.");
        p("Rumble, buttons and motion for this game. What is not set here follows Settings.", "Вибрация, кнопки и гироскоп для этой игры. Незаданное берётся из Настроек.");
        p("Your amiibo and every one this game uses: what each does here, the game's data on it, and Import.", "Ваши amiibo для этой игры, их данные и импорт.");
        p("The second screen's page made for this game, and what that screen shows while it runs.", "Экран компаньона для этой игры.");
        p("Makes the game from your files: the base, its update and DLC, where it goes and how long it takes.", "Сборка игры из ваших файлов: база, обновления и DLC.");
        p("The game's files, its pack, its folders and its shortcut.", "Файлы игры, пакет, папки и ярлык на рабочий стол.");
        p("Your play time, the newest log for a bug report, and the game's details.", "Время игры, последний лог и информация об игре.");
        p("Everything about playing this game over the internet: online play with Nextendo, who plays, and why it may be off.", "Сетевая игра через Nextendo и её статус.");
        p("For testing and troubleshooting. Each switch starts at Auto.", "Для тестирования и отладки. По умолчанию все переключатели в режиме Авто.");

        p("Window", "Окно");
        p("3D scene", "3D-сцена");
        p("Aspect ratio", "Соотношение сторон");
        p("Hold 60 fps", "Удерживать 60 FPS");
        p("Full game speed", "Полная скорость игры");
        p("Full speed below 60 fps", "Полная скорость ниже 60 FPS");
        p("Full vegetation", "Полная растительность");
        p("Hidden layers off", "Откл. скрытые слои");
        p("Cheats", "Читы");
        p("Cheat files", "Файлы читов");
        p("Game language", "Язык игры");
        p("Rumble", "Вибрация");
        p("Button mapping", "Назначение кнопок");
        p("Controller layout", "Раскладка управления");
        p("Motion sensitivity", "Чувствительность гироскопа");
        p("Show the companion", "Показывать компаньон");
        p("Back up saves", "Создать копию сохранений");
        p("Restore saves", "Восстановить сохранения");
        p("Import save", "Импорт сохранения");
        p("Copy to another user", "Копировать другому пользователю");
        p("Delete save data", "Удалить сохранения");
        p("Export pack…", "Экспорт пакета…");
        p("Import pack…", "Импорт пакета…");
        p("Add to home screen", "Добавить ярлык на рабочий стол");
        p("Try again", "Попробовать снова");
        p("Report how it runs…", "Отправить отчёт о работе…");
        p("GPU timing", "Тайминги GPU");
        p("Instanced draws", "Инстансинг отрисовки");
        p("Classic render passes", "Классические рендер-проходы");
        p("Background pipelines", "Фоновая компиляция шейдеров");
        p("Background GPL optimization", "Фоновая оптимизация шейдеров (GPL)");
        p("Uniform vec4 loads", "Векторизация UBO (vec4)");
        p("ADPF power efficiency", "Энергоэффективность ADPF (Android 15+)");
        p("RAM saver", "Экономия ОЗУ");
        p("Pause on return", "Пауза при возврате");
        p("Advanced switches", "Расширенные переключатели");
        p("Extra environment", "Доп. переменные среды");
        p("Shader update available", "Доступно обновление шейдеров");
        p("Shader update", "Обновление шейдеров");
        p("Update shaders", "Обновить шейдеры");

        // ---- In-game SidePanel, Rail, GameMenu, PeanutsTab, ModsTab ----
        p("Performance", "Производительность");
        p("General", "Общее");
        p("Mods", "Моды");
        p("Players", "Игроки");
        p("Game", "Игра");
        p("This game", "Эта игра");
        p("This menu", "Это меню");
        p("In-game menus", "Меню в игре");
        p("Picture quality", "Качество картинки");
        p("Filter", "Фильтр");
        p("Back to the game", "Вернуться в игру");
        p("Pause the game", "Поставить на паузу");
        p("Resume the game", "Продолжить игру");
        p("Quick menu", "Быстрое меню");
        p("Game menu", "Меню игры");
        p("Back up the save", "Бэкап сохранения");
        p("Stop the game", "Остановить игру");
        p("Stop the game?", "Остановить игру?");
        p("Keep playing", "Продолжить игру");
        p("Unsaved progress is lost. The log stays for Share log.", "Несохранённый прогресс будет потерян. Лог сохранится для отправки.");
        p("Close the panel, back to the game", "Закрыть панель и вернуться в игру");
        p("Let the game decide", "На усмотрение игры");
        p("Lower saves battery and heat.", "Ниже — меньше расход батареи и нагрев.");
        p("The game keeps its normal speed at 30 or 40 fps.", "Игра сохраняет обычную скорость при 30 или 40 FPS.");
        p("Never drops to 30 by itself. May slow down in heavy scenes.", "Не сбрасывает сама до 30 FPS. В тяжёлых сценах возможны замедления.");
        p("Restart the game to apply this.", "Перезапустите игру для применения.");
        p("Restart the game to apply", "Перезапустите игру для применения");
        p("Restart the game?", "Перезапустить игру?");
        p("Save in the game first", "Сначала сохранитесь в игре");
        p("The game stops and starts again with the mods as they are now. Progress since the last save is lost.", "Игра перезапустится с текущими модами. Прогресс после последнего сохранения будет потерян.");
        p("No save yet", "Сохранений пока нет");
        p("Backing up", "Сохранение копии");
        p("This game has no save yet.", "У этой игры пока нет сохранений.");
        p("No log of this game yet.", "Логов этой игры пока нет.");
        p("Two menus", "Два меню");
        p("One menu at the right", "Одно меню справа");
        p("Right now", "Сейчас");
        p("This session", "Эта сессия");
        p("Session card", "Карточка сессии");
        p("Session report", "Отчёт о сессии");
        p("Peanuts session report", "Отчёт о сессии Peanuts");
        p("Battery target", "Цель по батарее");
        p("Smoother next start", "Плавнее при следующем запуске");
        p("Where do you want to go next?", "Куда перейти дальше?");
        p("Where you left off", "На чём остановились");
        p("Did not load", "Не загрузилось");
        p("Not in a local room", "Не в локальной комнате");

        // ---- Overlay (Hud.java & HudSettings.java) ----
        p("1% low", "1% мин");
        p("Frame", "Кадр");
        p("CPU clock", "ЦП");
        p("Temp", "Темп.");
        p("Power", "Расход");
        p("Battery", "Батарея");
        p("RAM", "ОЗУ");
        p("Frame time", "Время кадра");
        p("Frame time graph", "График времени кадра");
        p("Temperature", "Температура");
        p("Memory in use", "Использование ОЗУ");
        p("Memory of the game", "Память игры");
        p("GPU load and clock", "Загрузка и частота GPU");
        p("CPU clocks", "Частоты ЦП");
        p("Build tag", "Метка сборки");
        p("Heat dot", "Индикатор нагрева");
        p("Frame rate and frame time", "FPS и время кадра");
        p("Power, beside the battery", "Расход рядом с батареей");

        // ---- TouchPage ----
        p("For all games", "Для всех игр");
        p("This game's own settings", "Настройки только для этой игры");
        p("As for all games", "Как для всех игр");
        p("Its own settings and layout", "Свои настройки и раскладка");
        p("Its own settings", "Свои настройки");
        p("Its own layout", "Своя раскладка");
        p("Layout", "Раскладка");
        p("Edit layout", "Изменить раскладку");
        p("Games with their own layout", "Игры со своей раскладкой");
        p("Buttons shown", "Отображаемые кнопки");
        p("Snap to grid", "Привязка к сетке");
        p("A moved control lands on the grid", "Элементы выравниваются по сетке");
        p("Grid size", "Размер сетки");
        p("Editor background", "Фон редактора");
        p("Export layout", "Экспорт раскладки");
        p("Import layout", "Импорт раскладки");
        p("Hide after no touch", "Скрывать без касаний");
        p("Show / hide button", "Кнопка показа/скрытия");
        p("The small button at the top centre that hides the controls", "Небольшая кнопка сверху по центру для скрытия кнопок");
        p("Spacing across", "Отступ по горизонтали");
        p("Spacing up and down", "Отступ по вертикали");
        p("Offset across", "Сдвиг по горизонтали");
        p("Offset up and down", "Сдвиг по вертикали");
        p("Tap the preview to edit and try the controls full screen.", "Нажмите на предпросмотр, чтобы настроить кнопки на весь экран.");

        // ---- ThemePage & Themes ----
        p("Black", "Чёрная");
        p("Aurora", "Сияние");
        p("Contours", "Контуры");
        p("Horizon", "Горизонт");
        p("Paper", "Бумага");
        p("Monochrome", "Монохром");
        p("Liquid frost", "Жидкий лёд");
        p("Iridescent", "Перламутр");
        p("Lens", "Линза");
        p("Game art", "Арт игры");
        p("Winter", "Зима");
        p("Accent", "Акцент");
        p("Background", "Фон");
        p("Ground", "Основа");
        p("Panels", "Панели");
        p("Corners", "Углы");
        p("Lighten", "Осветление");
        p("Controller focus", "Фокус геймпада");
        p("From your picture", "Из вашего изображения");
        p("Choose another picture", "Выбрать другое изображение");
        p("A tap uses the theme at once; Custom opens its own page. Classic is the app's own look.", "Нажатие сразу включает тему; «Свой» открывает редактор.");

        // ---- UsersPage ----
        p("Who's playing?", "Кто играет?");
        p("Add a user", "Добавить пользователя");
        p("Change picture", "Сменить аватар");
        p("Show saves", "Показать сохранения");
        p("Remove user", "Удалить пользователя");
        p("Playing now", "Играет сейчас");
        p("No saves yet. Each game keeps a save for every user.", "Сохранений пока нет. Для каждого пользователя они хранятся отдельно.");
        p("No Miis yet, shared by every user", "Mii пока нет (общие для всех пользователей)");
        p("Name", "Имя");
        p("Your name in rooms", "Ваше имя в комнатах");
        p("A user needs a name", "Укажите имя пользователя");
        p("Don't ask", "Не спрашивать");

        // ---- SetupPage / AboutPage / UpdatePage / KitsPage ----
        p("Setting up Peanuts Native", "Настройка Peanuts Native");
        p("Allow file access", "Разрешить доступ к файлам");
        p("Keys, firmware and folders stay on this device.", "Ключи, прошивка и папки остаются только на этом устройстве.");
        p("Android opens its page for this app: turn the switch on, then come back here.", "Android откроет настройки доступа: включите переключатель и вернитесь сюда.");
        p("Plays your own Switch games natively on this device.", "Запускает ваши игры Switch нативно на этом устройстве.");
        p("Built on", "Собрано на");
        p("Made by", "Создано");
        p("Contributors", "Участники");
        p("In this app", "В этом приложении");
        p("Website", "Сайт");
        p("Close matches", "Похожие совпадения");
        p("Download companions", "Скачать компаньоны");
        p("You can leave this page. The download goes on while the app is open.", "Можно закрыть экран — загрузка продолжится в фоне.");
        p("Copy into the app", "Скопировать в приложение");
        p("Delete the copy", "Удалить копию");
        p("Keep both", "Оставить оба");
        p("Don't show for this game version again", "Больше не показывать для этой версии игры");

        // ---- SettingsHelp key descriptions (Russian) ----
        p("A folder the app looks in for your games: NSP, NSZ, XCI and XCZ files, .nup files and dump folders. Everything inside shows on Home. Open it to remove it from the list; its files stay where they are.", "Папка, в которой приложение ищет игры (NSP, NSZ, XCI, XCZ, .nup и распакованные дампы). Удаление из списка не удаляет сами файлы.");
        p("A folder with game updates and DLC as NSP or NSZ files, matched to their games by title ID. Open it to remove it from the list; its files stay where they are.", "Папка с обновлениями и DLC (NSP/NSZ), привязывается к играм по Title ID.");
        p("Where new builds are written, on the phone or on an SD card. The first folder is the default, and a game page can pick another.", "Папка, куда сохраняются собранные пакеты игр (внутренняя память или SD-карта).");
        p("Reads the folders again, for games you added or removed while the app was open.", "Повторно сканирует папки, чтобы найти добавленные или удалённые игры.");
        p("Your console's prod.keys. The app needs them to read inside NSP and XCI files and to build a game. They stay inside the app.", "Файл prod.keys вашей консоли. Нужен для чтения NSP/XCI и сборки игр. Хранится локально в приложении.");
        p("Your console's firmware, from a folder or a .zip. The app takes its fonts and Mii parts from it. Use the same version as your keys.", "Прошивка консоли (папка или .zip). Используется для системных шрифтов и Mii.");
        p("The Vulkan driver games run on: the phone's own, or one you installed. A game can have its own.", "Драйвер Vulkan для игр: системный или пользовательский (например, Turnip). Можно задать отдельно для каждой игры.");
        p("Docked draws as on a TV, up to 1080p. Handheld draws as on the Switch's own screen, up to 720p, which is lighter. Unset, each game uses its own mode.", "Док-станция — режим ТВ (до 1080p). Портативный — режим экрана Switch (до 720p, легче для GPU).");
        p("Draws the game's picture at a multiple of the size the game asks for. Above 1x is sharper and needs more of the GPU, below 1x is lighter. From the next start.", "Множитель разрешения рендера. Выше 1x — чётче, но тяжелее для GPU; ниже 1x — легче. Применяется со следующего запуска.");
        p("How the game's picture is scaled up to the screen. FSR and SGSR also sharpen it, the plain filters only scale.", "Способ масштабирования картинки на экран. FSR и SGSR добавляют резкость.");
        p("The highest frame rate games run at. A lower cap saves battery and keeps the device cooler.", "Максимальный лимит FPS. Более низкий лимит снижает нагрев и расход батареи.");
        p("Draws frames between the game's own, for smoother motion with a little more input delay. ZeroFG is built in. LSFG uses your own Lossless.dll.", "Дорисовывает промежуточные кадры для плавности (с небольшой задержкой ввода). ZeroFG встроен, LSFG использует ваш Lossless.dll.");
        p("Keeps the game's busiest threads off the small cores of the processor. Faster, and a little warmer.", "Убирает тяжёлые потоки игры с энергоэффективных ядер. Выше скорость, немного выше нагрев.");
        p("Shows the frame rate and other values over the game. Tap the row to pick what it shows.", "Показывает FPS, температуру, расход и другие метрики поверх игры.");
        p("Every switch the app's host offers, by area, with a search. Each starts at Auto, which writes nothing.", "Все переключатели движка по категориям с поиском. По умолчанию все в режиме Авто.");
        p("Every switch the app's host has for this game, by area, with a search. Each starts at Auto.", "Все переключатели движка для этой игры по категориям с поиском. По умолчанию — Авто.");
        p("Lines for the game's environment, for testers.", "Дополнительные переменные среды (KEY=VALUE) для этой игры.");
        p("The Vulkan driver this game runs on. A driver picked here is for this game only; Default follows Settings.", "Драйвер Vulkan для этой игры. «По умолчанию» использует драйвер из общих Настроек.");
        p("The highest frame rate this game runs at. A lower cap saves battery and keeps the device cooler. It changes at once in a running game.", "Ограничение FPS для этой игры. Снижение лимита уменьшает нагрев и расход. Применяется на лету.");
        p("Draws the game's picture at a multiple of the size it asks for. Above 1x is sharper and heavier, below 1x is lighter. From the next start.", "Масштаб разрешения рендера для этой игры. Применяется со следующего запуска.");
        p("Makes the game's pipelines in the background: a short pop-in instead of a stutter.", "Компилирует шейдеры в фоне: вместо фриза объект может появиться на долю секунды позже.");
        p("Rebuilds linked GPL pipelines in the background. Turn off on Turnip for lower watts, cooler SoC, fewer cache writes and no compile queue stalls.", "Пересобирает слинкованные GPL-шейдеры в фоне. Выключите на Turnip: меньше нагрев и ватты, нет очередей компиляции и лишних записей кэша без потери FPS.");
        p("Rewrites dynamic-offset UBO scalar reads into vec4 loads at module load (DM_VK_UBO_VEC=1). Reduces GPU time and watts on Turnip in shader-heavy games.", "Объединяет скалярные чтения UBO в vec4-загрузки при загрузке шейдера (DM_VK_UBO_VEC=1). Снижает нагрузку GPU и ватты на Turnip в тяжёлых шейдерах.");
        p("Asks Android 15+ ADPF to prefer power efficiency over aggressive boosts (DM_VK_ADPF_EFF=1). May lower heat and watts on stable frame-rate games.", "Переводит ADPF (Android 15+) в энергоэффективный режим без агрессивного разгона ядер (DM_VK_ADPF_EFF=1). Может снизить нагрев и расход при стабильном FPS.");
        p("Keeps texture data in a file instead of compressed memory. Needs gigabytes free.", "Хранит часть текстур на диске вместо ОЗУ. Требует несколько ГБ свободного места.");
        p("When you come back to the game from another app, it waits paused until a tap.", "При возврате из другого приложения игра остаётся на паузе до касания.");
        p("Sends the newest log of a run of this game, for a bug report.", "Отправить/сохранить последний лог запуска этой игры.");
        p("Sends the newest log of a run or a build of this game, for a bug report.", "Отправить/сохранить последний лог запуска или сборки этой игры.");
        p("Sends the newest log of a game run or of a build, for a bug report.", "Отправить/сохранить последний лог запуска или сборки.");
        p("Search every setting", "Поиск по всем настройкам");
        p("Search settings", "Поиск настроек");
        p("A row's name, a word of what it does or its value. Advanced's switches are found too.", "Название настройки, её значение или описание. Поиск также ищет в разделе «Для разработчиков».");
        p("Nothing matches. Try another word, or a word of what the setting does.", "Ничего не найдено. Попробуйте другое слово или описание настройки.");
        p("For testing. Every switch at Auto", "Для тестов. Все переключатели на «Авто»");
        p("Back up, restore and import", "Резервная копия, восстановление и импорт");
        p("Rebuild, import again", "Пересобрать, импортировать заново");
        p("Not built yet", "Ещё не собрано");
        p("Import pack, home screen shortcut", "Импорт пакета, ярлык на главный экран");
        p("Pack, folders and shortcut", "Пакет, папки и ярлык");
        p("Build log and title ID", "Лог сборки и Title ID");
        p("Share log, title ID and folders", "Поделиться логом, Title ID и папками");
        p("Rumble on", "Вибрация вкл.");
        p("Rumble off", "Вибрация выкл.");
        p("buttons as in Settings", "кнопки как в Настройках");
        p("own buttons", "свои кнопки");

        // ---- MainActivity & Settings subtitles/values ----
        p("Settings (X)", "Настройки (X)");
        p("Player wiki", "Вики для игроков");
        p("Building, playing, updating and what to try when something fails (opens the browser)", "Сборка, запуск, обновления и решение проблем (открывается в браузере)");
        p("Performance and picture", "Производительность и графика");
        p("Layout, when it shows, size, opacity and vibration", "Раскладка, отображение, размер, прозрачность и вибрация");
        p("Where the game sits on this screen", "Положение экрана игры на дисплее");
        p("Open the in-game panel with a controller", "Открывать внутриигровую панель с геймпада");
        p("Keeps the busiest threads off the small cores", "Не даёт тяжёлым потокам уходить на малые ядра");
        p("For all games. A game can have its own choice in the in-game menu", "Для всех игр. В игре можно выбрать отдельно через меню");
        p("The same look on a game's companion screen", "Такой же вид на экране-компаньоне игры");
        p("Search every switch; each starts at Auto", "Поиск по всем параметрам; по умолчанию — Авто");
        p("Game, pack and save folders", "Папки игр, пакетов и сохранений");
        p("Remove leftovers and old files; never saves", "Удаление временных и старых файлов; сохранения не трогаются");
        p("While Home shows a game being prepared", "Пока на главном экране идёт подготовка игры");
        p("Can this phone run your games?", "Потянет ли это устройство ваши игры?");
        p("Needs no game", "Игра не требуется");
        p("The newest log", "Последний лог");
        p("Your reports, their replies and fixes to try", "Ваши отчёты, ответы и предложенные исправления");
        p("A daily check: a notice when a report gets a reply, a review or a fix", "Ежедневная проверка: уведомление при ответе или исправлении по отчёту");
        p("A report with the newest log, to peanuts-native.dev", "Отчёт с последним логом на peanuts-native.dev");
        p("Showing the rows made for testing: Advanced resolution, Upscaler and Dynamic resolution", "Показаны пункты для тестирования: расширенное разрешение, апскейлер и динамическое разрешение");
        p("Hidden: a game with Resolution choices shows just those", "Скрыто: для игр с пресетами разрешения показываются только они");
        p("Lets adb commands add games, start Prepare and install GPU drivers. Off: only you, in the app", "Разрешает командам adb добавлять игры, запускать подготовку и ставить драйверы GPU. Выкл: только вручную");
        p("Turn ADB control on?", "Включить управление по ADB?");
        p("Turn on", "Включить");
        p("Not in this build", "Не входит в эту сборку");
        p("Install unknown apps", "Установка из неизвестных источников");
        p("The game stopped unexpectedly", "Игра неожиданно завершилась");
        p("Ready · update", "Готово · обновление");
        p("Ready · shader update starting", "Готово · запуск обновления шейдеров");
        p("Ready · updating shaders", "Готово · обновление шейдеров");
        p("Ready · shaders need one update", "Готово · нужно обновить шейдеры");
        p("Ready · shader update waits for the other game's preparing", "Готово · обновление шейдеров ждёт подготовку другой игры");
        p("Why?", "Почему?");
        p("Save folder gone", "Папка сохранений пропала");
        p("Saves folder out of reach", "Папка сохранений недоступна");
        p("Game's save folder gone", "Папка сохранений игры пропала");
        p("Game file gone", "Файл игры пропал");
        p("Build not finished", "Сборка не завершена");
        p("No build", "Нет сборки");
        p("Build unfinished", "Сборка не завершена");
        p("Fix the save folder", "Исправить папку сохранений");
        p("Shaders need one update", "Требуется обновление шейдеров");
        p("Save folder overlaps game", "Папка сохранений пересекается с игрой");
        p("This game has no build that fits, and these game files cannot be built from here. Pick a build on the game page under Folders.", "Для этой игры нет подходящей сборки, и эти файлы нельзя собрать здесь. Выберите сборку в разделе «Папки» на странице игры.");
        p("Untested: it may not start or may crash. Play asks first.", "Не проверено: игра может не запуститься или вылететь. Перед запуском будет запрос.");
        p("The pack is for another update of this game. Prepare again rewrites the game's code (a few minutes; shaders are kept).", "Пакет собран для другого обновления игры. «Подготовить заново» пересоберёт код (пара минут; шейдеры сохранятся).");
        p("Shaders up to date: nothing to translate.", "Шейдеры актуальны: пересборка не требуется.");
        p("This app version needs new shaders. Prepare shaders translates them from your dump (the game's code is kept).", "Этой версии приложения нужны новые шейдеры. Они будут пересобраны из вашего дампа (код игры сохранится).");
        p("The pack has no shaders for this app version.", "В пакете нет шейдеров для этой версии приложения.");

        // ---- GameSettings values, says, and dialogs ----
        p("Your own values stay: change any setting below.", "Ваши значения сохраняются: меняйте любые настройки ниже.");
        p("The in-game panel changes the upscaler and the window while the game runs; the rest applies at the next start.", "Панель в игре меняет апскейлер и окно на лету; остальное применяется со следующего запуска.");
        p("The in-game panel changes the frame rate cap, Hold 60 fps, Full game speed and frame generation while the game runs.", "Панель в игре меняет лимит FPS, удержание 60 FPS, полную скорость и генерацию кадров на лету.");
        p("These apply at the next start.", "Применяется со следующего запуска.");
        p("Never drops to 30; less even under 60", "Не сбрасывает до 30; менее ровно ниже 60 FPS");
        p("Drops to 30 when 60 does not hold", "Сбрасывает до 30, когда не держит 60 FPS");
        p("Normal speed when the frame rate drops", "Нормальная скорость игры при падении FPS");
        p("Slows down with the frame rate", "Замедляется вместе с падением FPS");
        p("All grass and foliage", "Вся трава и листва");
        p("Less grass and foliage, less GPU work", "Меньше травы и листвы — ниже нагрузка на GPU");
        p("Skips layers drawn over later", "Пропускает перекрытые слои");
        p("Draws every layer", "Рисует все слои");
        p("Needs Prepare again: patches the game's code (Storage › Prepare again)", "Нужна повторная подготовка: патчит код игры (Хранилище › Подготовить заново)");
        p("The controller, or the phone without one", "Геймпад, либо телефон если геймпад не подключён");
        p("No rumble", "Без вибрации");
        p("How far the phone's gyro turns the aim; from the next start", "Чувствительность гироскопа при прицеливании; со следующего запуска");
        p("What the game's GPU timestamps measure: per segment lets its dynamic resolution see the real GPU time", "Что измеряют GPU-метки игры: по сегментам позволяет динамическому разрешению видеть реальное время GPU");
        p("Repeated meshes drawn as one", "Повторяющиеся меши рисуются за один вызов");
        p("One draw per mesh", "Отдельный вызов на каждый меш");
        p("Less CPU a pass on Qualcomm's driver", "Меньше нагрузки на CPU на драйвере Qualcomm");
        p("Dynamic rendering", "Динамический рендеринг");
        p("A short pop-in, not a stutter", "Кратковременное появление объекта вместо фриза");
        p("Made when first drawn: may stutter", "Компиляция при первом показе: возможны фризы");
        p("Rebuilds GPL pipelines in the background: may warm the phone and delay new pipelines", "Пересобирает GPL-шейдеры в фоне: может греть SoC и задерживать новые шейдеры");
        p("Off (DM_VK_GPL_OPT=0): cooler, lower watts, no compile stalls or extra cache writes", "Выкл (DM_VK_GPL_OPT=0): ниже нагрев и ватты, без задержек и лишних записей кэша");
        p("On (DM_VK_UBO_VEC=1): batches constant-component UBO reads into vec4 loads", "Вкл (DM_VK_UBO_VEC=1): объединяет чтения UBO в vec4-загрузки");
        p("Off: standard scalar UBO loads", "Выкл: стандартные скалярные чтения UBO");
        p("On (DM_VK_ADPF_EFF=1): prefers lower clocks and cooler thermals on Android 15+", "Вкл (DM_VK_ADPF_EFF=1): мягкие частоты и ниже нагрев (Android 15+)");
        p("Off: standard ADPF performance boost", "Выкл: стандартный буст ADPF");
        p("Native 1x fragment scale", "Фрагментный масштаб 1×");
        p("On (DM_VK_NATIVE_ONE=1): folds fragment render_scale loads to 1.0 at 1x (locks live scale to 1x)", "Вкл (DM_VK_NATIVE_ONE=1): подставляет 1.0 в шейдерах при 1× (фиксирует живой масштаб на 1×)");
        p("Off: dynamic render_scale reads (live scale works)", "Выкл: обычное чтение render_scale (живой масштаб работает)");
        p("Specializes fragment shaders at 1x resolution by folding render_scale reads to 1.0 (DM_VK_NATIVE_ONE=1). Saves GPU time in full-res passes; disables live resolution scale changes while active.", "Специализирует фрагментные шейдеры в 1×, заменяя чтение render_scale на константу 1.0 (DM_VK_NATIVE_ONE=1). Снижает нагрузку GPU в полноэкранных проходах; отключает смену масштаба на лету пока активно.");
        p("Direct transform feedback", "Прямой Transform Feedback");
        p("On (DM_VK_TF_DIRECT=1): avoids staging copies for eligible transform feedback", "Вкл (DM_VK_TF_DIRECT=1): запись Transform Feedback напрямую без промежуточных копий");
        p("Off: standard staged transform feedback", "Выкл: стандартный Transform Feedback через буфер");
        p("Binds eligible transform feedback outputs directly without staging buffer copies (DM_VK_TF_DIRECT=1). Cuts GPU barrier and copy time in games using transform-feedback skinning.", "Привязывает буферы Transform Feedback напрямую без промежуточного копирования (DM_VK_TF_DIRECT=1). Уменьшает барьеры и копирования GPU в играх со скиннингом через TF.");
        p("Game volume", "Громкость игры");
        p("Mute", "Без звука");
        p("The app's own output volume for games (from Mute to 100%), without changing Android's media volume. Can also be adjusted live in the in-game panel's General tab.", "Собственная громкость звука игр в приложении (от «Без звука» до 100%), не затрагивая системную громкость Android. Также регулируется на лету во вкладке «Общие» игровой панели.");
        p("The game's own output volume (Mute to 100%), without changing Android's media volume.", "Собственная громкость игры (от «Без звука» до 100%), не меняя громкость Android.");
        p("The size the game's picture is drawn at. Changes now.", "Размер отрисовки картинки игры. Применяется сразу.");
        p("SGSR sharpness", "Резкость SGSR");
        p("Anisotropic filtering", "Анизотропная фильтрация");
        p("Mipmap sharpness", "Чёткость мипмапов (LOD)");
        p("Color vibrance", "Насыщенность (Vibrance)");
        p("Micro-contrast", "Микроконтраст");
        p("Image enhancement", "Улучшение картинки");
        p("Auto (game's own)", "Авто (как в игре)");
        p("Low (-0.15, safest)", "Лёгкая (-0.15, безопасно)");
        p("Medium (-0.30, balanced)", "Средняя (-0.30, баланс)");
        p("High (-0.50, crisp)", "Высокая (-0.50, чётко)");
        p("Low (-0.15)", "Лёгкая (-0.15)");
        p("Medium (-0.30)", "Средняя (-0.30)");
        p("High (-0.50)", "Высокая (-0.50)");
        p("Crisp", "Чёткая");
        p("10% (subtle)", "10% (мягко)");
        p("20% (balanced)", "20% (баланс)");
        p("30% (vivid)", "30% (ярко)");
        p("40% (rich)", "40% (сочно)");
        p("Light (8%)", "Лёгкий (8%)");
        p("Medium (15%)", "Средний (15%)");
        p("Deep (22%)", "Глубокий (22%)");
        p("Light", "Лёгкий");
        p("Deep", "Глубокий");
        p("Edge sharpening strength for SGSR 1. Changes now.", "Сила резкости граней SGSR 1. Применяется сразу.");
        p("Lifts muted and hazy colors without clipping saturated ones. Changes now.", "Усиливает тусклые и дымчатые цвета, не пережигая яркие. Применяется сразу.");
        p("Gentle S-curve contrast without crushing blacks or clipping highlights. Changes now.", "Мягкий S-контраст без провала теней и засвета бликов. Применяется сразу.");
        p("How strongly SGSR 1 sharpens edges (0 = bilinear without edge pass, Default = Qualcomm 2.0). Changes at once in a running game.", "Сила резкости граней SGSR 1 (Выкл = чистый bilinear, По умолч. = стандарт Qualcomm 2.0). Применяется сразу в игре.");
        p("How strongly SGSR 1 sharpens edges (Off = bilinear without edge pass, Default = 2.0). A game can have its own, and the quick menu changes it live.", "Сила резкости граней SGSR 1 (Выкл = bilinear без прохода резкости, По умолч. = 2.0). Можно менять на лету в быстром меню.");
        p("Forces 2x, 4x, or 8x anisotropic filtering on mipmapped color textures so floors, roads, and walls stay sharp at oblique angles without hurting watts. From the next start.", "Принудительная анизотропная фильтрация 2×, 4× или 8× для цветных мипмап-текстур: полы, дороги и стены под углом становятся чёткими почти без роста ватт. Со следующего запуска.");
        p("Forces 2x, 4x, or 8x anisotropic filtering on mipmapped color textures so surfaces stay sharp at angles at virtually zero power cost. From the next start.", "Принудительная анизотропная фильтрация 2×, 4× или 8× для цветных мипмап-текстур: поверхности под углом остаются чёткими почти без расхода энергии. Со следующего запуска.");
        p("Applies a small safe negative mipmap LOD bias (-0.15, -0.30, or -0.50) to trilinear color textures only, skipping blur and shadow samplers. From the next start.", "Небольшой безопасный сдвиг мипмапов (-0.15, -0.30 или -0.50) только для трилинейных цветных текстур, без затрагивания размытий и теней. Со следующего запуска.");
        p("Smart vibrance in the present pass: boosts muted and hazy tones while protecting already saturated colors. Zero extra passes; changes at once in a running game.", "Умная насыщенность прямо в шейдере вывода: оживляет блёклые и дымчатые тона, не пережигая яркие цвета. 0 лишних проходов, применяется сразу в игре.");
        p("Smart vibrance in the present pass that lifts muted and hazy colors without clipping saturated ones. Zero extra passes; changes live in the quick menu.", "Умная насыщенность в шейдере вывода: оживляет тусклые тона, защищая насыщенные цвета. 0 лишних проходов, меняется на лету в быстром меню.");
        p("Gentle monotonic S-curve contrast in the present pass without crushing shadows or clipping highlights. Zero extra passes; changes at once in a running game.", "Мягкий монотонный S-контраст в шейдере вывода без провала теней и засвета бликов. 0 лишних проходов, применяется сразу в игре.");
        p("Gentle S-curve micro-contrast in the present pass without crushing blacks or clipping highlights. Zero extra passes; changes live in the quick menu.", "Мягкий S-микроконтраст в шейдере вывода без провала теней и пересветов. 0 лишних проходов, меняется на лету в быстром меню.");
        p("Texture data in a file: needs GBs free", "Текстуры в файле на диске: нужны свободные ГБ");
        p("Texture data in compressed RAM", "Текстуры в сжатой ОЗУ");
        p("Busy threads off the small cores", "Тяжёлые потоки не уходят на малые ядра");
        p("Android places the threads", "Потоки распределяет Android");
        p("Back from the background: paused until a tap", "После возврата из фона: пауза до касания");
        p("Back from the background: runs at once", "После возврата из фона: сразу продолжает работу");
        p("The game will follow global settings. Extra environment lines are kept.", "Игра вернётся к общим настройкам. Дополнительные переменные среды сохранятся.");
        p("The settings you changed for this game that have a recommendation for this phone take it again. Your other settings stay.", "Изменённые настройки, для которых есть рекомендация под это устройство, вернутся к рекомендуемым. Остальные сохранятся.");
        p("System driver", "Системный драйвер");
        p("Game owned", "По умолчанию игры");
        p("Per segment", "По сегментам");
        p("Per submission", "На сабмит");
        p("Switch 2 Edition", "Switch 2 Edition");
        p("Link Play", "Сетевая игра (Link Play)");
        p("Peanuts Online", "Peanuts Онлайн");

        // ---- AdvancedPage ----
        p("Reset all", "Сбросить все");
        p("Every row you set under Advanced goes back to Auto, for every game.", "Все заданные параметры в «Расширенных» вернутся к «Авто» для всех игр.");
        p("Every switch starts at Auto: nothing is written and the app decides. A change applies at the next start; a line in env.txt or Extra environment wins.", "По умолчанию все параметры в «Авто»: ничего не переопределяется. Изменения применяются со следующего запуска; строки в env.txt или «Доп. переменных среды» имеют приоритет.");
        p("Search a name, a symptom or DM_...", "Поиск по названию, проблеме или DM_...");
        p("Nothing matches.", "Ничего не найдено.");
        p("Nothing matches. Turn on Developer to search every switch.", "Ничего не найдено. Включите «Разработчику» для поиска по всем параметрам.");
        p("Nothing to set here.", "Здесь нет параметров.");
        p("Nothing to set here. Experimental shows the rest.", "Здесь нет параметров. Включите «Экспериментально», чтобы показать остальные.");
        p("Search finds more switches.", "Через поиск можно найти больше параметров.");
        p("Not a value this row takes", "Недопустимое значение для этого параметра");

        // ---- LibrarySettings ----
        p("Firmware and keys should be the same version.", "Прошивка и ключи должны быть одной версии.");
        p("Install mod…", "Установить мод…");
        p("Reading the firmware…", "Чтение прошивки…");
        p("A new build starts only while the phone charges", "Новая сборка запускается только на зарядке");
        p("Delete original dumps of games already built", "Удалять исходные дампы уже собранных игр");
        p("The companion's screen follows the main screen's brightness", "Яркость экрана-компаньона следует за основным экраном");
        p("Make your own Miis for games", "Создавайте собственных Mii для игр");
        p("Cheats and mods in the quick menu", "Читы и моды в быстром меню");
        p("Also offer a new version on its first day, before it is a full release", "Предлагать новые версии в первый день, до официального релиза");
        p("Games find your amiibo on Peanuts' stand, from their next start. Off: they find none, as before.", "Игры видят ваши amiibo со стенда Peanuts со следующего запуска. Выкл: amiibo не видны.");
        p("Turning this on downloads each amiibo's picture from AmiiboAPI on GitHub (raw.githubusercontent.com) when a page shows it. Off: Peanuts' own card, nothing downloaded.", "При включении изображения amiibo загружаются с AmiiboAPI (GitHub). Выкл: стандартные карточки без загрузки.");
        p("Pages for your games on the second screen", "Страницы-компаньоны для игр на втором экране");
        p("Pages for your games beside them, or in the in-game menu", "Страницы-компаньоны рядом с игрой или в игровом меню");
        p("Used by games and companions. Missing characters in Android's fonts can prevent a game from starting.", "Используются играми и компаньонами. Отсутствующие символы в шрифтах Android могут мешать запуску игры.");
        p("On: no .nup copy for NSP and XCI", "Вкл: без создания копии .nup для NSP и XCI");
        p("Off: imports into a .nup copy", "Выкл: импорт с созданием копии .nup");
        p("Off. Tap to follow the system's touch feedback setting again.", "Выкл. Нажмите, чтобы снова следовать системным настройкам виброотклика.");
        p("System: follows Android's touch feedback setting. Tap to turn the app's own haptics off.", "Системные: следует настройкам Android. Нажмите, чтобы отключить виброотклик приложения.");
        p("Reduced: fades and progress only. Tap to follow the system's animation setting again.", "Упрощённые: только плавные переходы и прогресс. Нажмите для системных анимаций.");
        p("System: follows Android's animation setting. Tap for reduced motion (fades and progress only).", "Системные: следует настройкам анимации Android. Нажмите для упрощённых анимаций.");
        p("On: soft sounds for each step, choice and Play. Silent when Android's touch sounds are off or the phone is on silent.", "Вкл: мягкие звуки интерфейса и запуска. Тихо, если отключены системные звуки нажатий.");
        p("Off. Tap for soft sounds on each step, choice and Play, here and in the in-game menus.", "Выкл. Нажмите, чтобы включить мягкие звуки интерфейса.");
        p("On: music or a video keeps playing beside the game.", "Вкл: музыка или видео продолжают играть фоном во время игры.");
        p("Off: starting a game pauses music or a video.", "Выкл: запуск игры ставит музыку и видео на паузу.");
        p("On: messages for testers and the in-game menu's tool words show. Tap to turn them off.", "Вкл: показываются сообщения для тестеров и тех. термины в игровом меню. Нажмите, чтобы скрыть.");
        p("Off: no messages for testers, and the in-game menu in plain words. The log keeps them. Tap to show them.", "Выкл: без тех. сообщений и с простыми названиями в меню (логи всё сохраняют). Нажмите, чтобы включить.");
        p("On: games start on the other screen, the companion is on this one. Tap to swap back. Takes effect at the next game start.", "Вкл: игры запускаются на другом экране, компаньон на этом. Применяется со следующего запуска.");
        p("Off: games start on this screen, the companion is on the other one. Tap to swap, for a clip-on top screen. Takes effect at the next game start.", "Выкл: игры запускаются на этом экране, компаньон на другом. Применяется со следующего запуска.");
        p("Play on the TV: a game starts full screen on a TV or monitor. Tap to follow the system.", "Играть на ТВ: игра запускается на весь экран ТВ/монитора. Нажмите для системного режима.");
        p("System: a TV or monitor shows what Android sends it. Tap to start games on the TV instead.", "Системный: ТВ/монитор дублирует экран Android. Нажмите, чтобы запускать игры на ТВ.");
        p("On: a second screen shows the game you are on, with Play and its page. Tap to leave that screen to Android.", "Вкл: второй экран показывает текущую игру. Нажмите, чтобы оставить его системе.");
        p("Off: a second screen shows Android's own launcher while you are here. Tap to turn it on.", "Выкл: на втором экране остаётся лаунчер Android. Нажмите, чтобы включить.");
        p("On: with a controller connected, the game shares this screen with its companion. Arrange screens in the in-game menu moves them.", "Вкл: при подключённом геймпаде игра делит экран с компаньоном.");
        p("Off: the game keeps the whole screen; Companion in the in-game menu opens the companion over it.", "Выкл: игра занимает весь экран; компаньон открывается поверх через меню.");
        p("Play on the TV is on: the game goes to the TV, its companion stays on this device.", "Включён вывод на ТВ: игра идёт на ТВ, компаньон остаётся на этом устройстве.");
        p("On: while you play on this device, a connected TV or monitor shows the companion.", "Вкл: во время игры на этом устройстве ТВ/монитор показывает компаньон.");
        p("Off: the companion stays on this device.", "Выкл: компаньон остаётся на этом устройстве.");
        p("Needs Bottom screen on.", "Требуется включить «Нижний экран».");
        p("Android's own screen while you play. Tap for the game's live stats there.", "Стандартный экран Android во время игры. Нажмите, чтобы показывать статистику.");
        p("Stats: frame rate, frame times, GPU, CPU, temperature, battery and the game's RAM while you play. A four-finger tap on the game hides or shows it. Tap for the game's cover instead.", "Статистика: FPS, фреймтайм, GPU, CPU, температура, батарея и ОЗУ. Нажмите для переключения на обложку.");
        p("The game's cover stays on the second screen while you play. A four-finger tap on the game hides or shows it. Tap to leave it to Android.", "Обложка игры на втором экране. Нажмите, чтобы вернуть системный экран.");
        p("Reads the folders again", "Повторно сканировать папки");
        p("Needed to build a game (Build asks for them). Tap to pick the prod.keys from your own console.", "Нужны для сборки игр. Нажмите, чтобы выбрать prod.keys с вашей консоли.");
        p("Waiting for file access", "Ожидание доступа к файлам");

        // ---- SidePanel (in-game menu) ----
        p("The point moves to the rate the game picks itself.", "Точка соответствует частоте, выбранной самой игрой.");
        p("This build has no frame rate cap.", "В этой сборке нет ограничения FPS.");
        p("This game picks its own frame rate.", "Эта игра сама задаёт частоту кадров.");
        p("This game sets its own frame rate, so there is nothing to choose.", "Игра сама управляет частотой кадров, выбирать нечего.");
        p("Move the point to set your own limit.", "Передвиньте точку, чтобы задать свой лимит.");
        p("As when a Switch leaves its dock. Some games change at their next scene.", "Как при снятии Switch с дока. В некоторых играх применяется при смене сцены.");
        p("Console mode: this host cannot change it while the game runs; it applies at the next start", "Режим консоли: применяется только со следующего запуска");
        p("How small the game may draw for a moment when a scene gets heavy.", "Насколько сильно игра может снижать разрешение в тяжёлых сценах.");
        p("Lower is faster and softer. The 3D picture changes at the next start.", "Ниже — быстрее и мягче. 3D-разрешение меняется со следующего запуска.");
        p("The size the game draws at.", "Разрешение рендера игры.");
        p("The size the game draws at, from its next start.", "Разрешение рендера игры со следующего запуска.");
        p("Resolution: this host cannot change the window live; it applies at the next start", "Разрешение: применяется со следующего запуска");
        p("Bilinear (fastest, softest)", "Билинейный (быстрее, мягче)");
        p("Bilinear", "Билинейный");
        p("Fastest, softest", "Быстрее и мягче");
        p("Brings the picture to the size of your screen.", "Масштабирует картинку под размер экрана.");
        p("Steady", "Стабильно");
        p("Clear shows more in motion and may flicker.", "Режим «Чётко» лучше в движении, но может мерцать.");
        p("Every edge as crisp as it gets.", "Максимальная чёткость граней.");
        p("Sharpens the picture after upscaling.", "Повышает резкость после апскейла.");
        p("Method", "Метод");
        p("Adds frames between the game's own. LSFG needs your Lossless.dll.", "Добавляет промежуточные кадры. Для LSFG нужен ваш Lossless.dll.");
        p("Target", "Цель");
        p("The frame rate to reach. Fixed adds the same number of frames each time.", "Целевой FPS. Фиксированный режим добавляет постоянное число кадров.");
        p("Frames shown", "Кадров на выходе");
        p("For each frame the game draws.", "На каждый кадр, отрисованный игрой.");
        p("Motion detail", "Детализация движения");
        p("Lower is faster.", "Ниже — быстрее.");
        p("No numbers over the game.", "Без показателей поверх игры.");
        p("The frame rate and its graph.", "Счётчик FPS и график.");
        p("Adds heat, power and battery.", "Добавляет температуру, мощность и батарею.");
        p("Everything, with GPU, CPU and memory.", "Всё, включая GPU, CPU и память.");
        p("Pick each line yourself.", "Выберите нужные строки вручную.");
        p("Performance overlay", "Оверлей производительности");
        p("Lines", "Строки");
        p("Choose what the overlay shows.", "Выберите, что показывать в оверлее.");
        p("Style and position", "Стиль и положение");
        p("How the overlay looks and where it sits.", "Внешний вид и расположение оверлея.");
        p("Screen filter", "Фильтр экрана");
        p("Makes the picture look like an old screen.", "Имитирует старый экран.");
        p("Also on the bottom screen", "Также на нижнем экране");
        p("The companion gets the same filter.", "Применяет фильтр и к компаньону.");
        p("Restart the game to apply Fill.", "Перезапустите игру для применения «Заполнить».");
        p("Restart the game to leave Fill.", "Перезапустите игру для выхода из «Заполнить».");
        p("Fit keeps the game's shape, Stretch fills the screen", "«Вписать» сохраняет пропорции, «Растянуть» заполняет экран");
        p("Shape", "Пропорции");
        p("Size", "Размер");
        p("Smaller leaves room for the on-screen controls.", "Меньший размер оставляет место под экранные кнопки.");
        p("For testers: the window and the 3D scene set apart", "Для тестеров: раздельная настройка окна и 3D-сцены");

        // ---- AboutPage & DriverActivity ----
        p("Overview", "Обзор");
        p("Games", "Игры");
        p("Credits", "Авторы");
        p("Licenses", "Лицензии");
        p("Peanuts cracked", "Орешков расколото");
        p("The list of games is not in this build.", "Список игр не включён в эту сборку.");
        p("Search the games", "Поиск игр");
        p("Clear the search", "Очистить поиск");
        p("With a dual-screen companion", "С компаньоном для второго экрана");
        p("In your library", "В вашей библиотеке");
        p("Not in your library.", "Нет в вашей библиотеке.");
        p("Letter", "Буква");
        p("Keyboard", "Клавиатура");
        p("Everyone on GitHub", "Участники на GitHub");
        p("Thanks to everyone who tested a game on their device and wrote what they saw.", "Спасибо всем, кто тестировал игры на своих устройствах и делился результатами.");
        p("Default (System)", "По умолчанию (Системный)");
        p("Your choice applies to this game on its next start.", "Выбор применится к этой игре при следующем запуске.");
        p("Your choice applies to games using the app default.", "Выбор применится к играм с драйвером по умолчанию.");
        p("This removes the driver for every game in the app. Games that picked it will use System.", "Драйвер будет удалён для всех игр. Игры, использовавшие его, перейдут на системный.");
        p("Remove driver", "Удалить драйвер");
        p("This source has no driver zips in its releases.", "В релизах этого источника нет архивов драйверов.");
        p("Show older releases", "Показать старые релизы");
        p("Hide notes", "Скрыть описание");
        p("Notes", "Описание");
        p("Installing", "Установка");
        p("Accept", "Принять");
        p("GitHub did not answer in time", "GitHub не ответил вовремя");

        // ---- GameHelp & SettingsHelp ----
        p("The size the game draws at. Higher is sharper and needs more of the GPU. From the next start.", "Разрешение рендера игры. Выше — чётче, но выше нагрузка на GPU. Со следующего запуска.");
        p("The size of the game's window, set apart from its 3D scene. For testers.", "Размер окна игры отдельно от 3D-сцены. Для тестирования.");
        p("The size of the game's 3D scene inside its window. Menus and text stay sharp. From the next start.", "Размер 3D-сцены внутри окна. Меню и текст остаются чёткими. Со следующего запуска.");
        p("Docked draws as on a TV, up to 1080p. Handheld draws as on the Switch's own screen, which is lighter, and turns on its touch screen.", "Док-станция рисует как на ТВ (до 1080p). Портативный режим — как на экране Switch (легче и с сенсором).");
        p("How the game's picture is scaled up to the screen. FSR and SGSR also sharpen it. It changes at once in a running game.", "Способ масштабирования картинки. FSR и SGSR также повышают резкость. Применяется на лету.");
        p("How much of the frames before the upscaler keeps. Steady hides shimmer, Clear shows less ghosting.", "Сколько данных прошлых кадров сохраняет апскейлер. «Стабильно» убирает мерцание, «Чётко» — меньше шлейфов.");
        p("How strongly the upscaler sharpens the picture. Higher is crisper and can show hard edges.", "Сила резкости апскейлера. Выше — чётче, но возможны жёсткие контуры.");
        p("How strongly FSR sharpens the picture. Higher is crisper and can show hard edges.", "Сила резкости FSR. Выше — чётче, но возможны жёсткие контуры.");
        p("Fit keeps the game's shape with bars at its sides, Stretch fills the screen, and Fill lets a game that can draw for this screen's shape fill it.", "«Вписать» сохраняет пропорции, «Растянуть» тянет на весь экран, «Заполнить» использует нативное соотношение сторон.");
        p("A wider picture where the game can draw one. From the next start.", "Широкоформатное изображение в поддерживаемых играх. Со следующего запуска.");
        p("Keeps the game at 60 when a frame is late, instead of dropping to 30.", "Удерживает 60 FPS при опоздании кадра вместо сброса до 30.");
        p("Keeps the game at its normal speed when the frame rate drops. Off, it slows down with the frame rate, as on the console.", "Сохраняет нормальную скорость игры при просадках FPS. Выкл: замедляется, как на консоли.");
        p("Lets the game draw smaller while a scene is heavy, so its frame rate holds.", "Снижает разрешение в тяжёлых сценах для удержания FPS.");
        p("Draws frames between the game's own, for smoother motion with a little more input delay. ZeroFG is built in. LSFG uses your own Lossless.dll. Default follows Settings.", "Дорисовывает промежуточные кадры ради плавности (с небольшой задержкой ввода). ZeroFG встроен; LSFG требует Lossless.dll.");
        p("Which game Play starts: the Switch game or its Switch 2 Edition. Both use one save.", "Какую версию запускать: обычную Switch или Switch 2 Edition. Сохранение общее.");
        p("All grass and foliage, or less of it for less work on the GPU.", "Полная растительность или упрощённая для снижения нагрузки на GPU.");
        p("Skips layers the picture covers anyway. Faster; turn it off if something is missing from the picture.", "Пропускает перекрытые слои. Быстрее; отключите, если пропали элементы картинки.");
        p("Plays together with a PC that hosts the game.", "Совместная игра с ПК-хостом.");
        p("The language the game starts in. Default follows the phone's language where the game has it.", "Язык запуска игры. По умолчанию используется язык устройства.");
        p("Lets this game rumble the controller, or the phone when no controller is connected.", "Вибрация на геймпаде или на телефоне без геймпада.");
        p("Which button of your controller presses which Switch button, for this game. Default follows Settings.", "Назначение кнопок геймпада для этой игры. По умолчанию — как в общих Настройках.");
        p("The touch buttons for this game: its own Show, Size, sticks and layout. What is not set here follows Settings.", "Сенсорные кнопки для этой игры: отображение, размер, стики и раскладка.");
        p("How far the phone's gyro turns the aim. From the next start.", "Чувствительность гироскопа при прицеливании. Со следующего запуска.");
        p("Copies the save into a backup you can bring back. The game and its save stay as they are.", "Создаёт резервную копию сохранения. Текущее сохранение не меняется.");
        p("Brings back a backup. The save you have now is backed up first.", "Восстанавливает резервную копию. Текущее сохранение предварительно сохраняется.");
        p("Gives this save to another user of this device. Their save is backed up first.", "Передаёт сохранение другому профилю. Его текущее сохранение предварительно копируется.");
        p("Backs the save up, then deletes it, so the game starts from the beginning.", "Делает резервную копию, затем удаляет сохранение — игра начнётся заново.");
        p("Makes the game's pack again from its dump, for what no longer fits.", "Пересобирает пакет игры из дампа.");
    }

    /** Translates a plain String into Russian, returning the original if unchanged. */
    public static String ts(String s) {
        if (s == null || s.isEmpty()) return s;
        String trimmed = s.trim();
        if (trimmed.isEmpty()) return s;
        // Fast reject: paths, env keys, pure numbers, or already containing Cyrillic
        char c0 = trimmed.charAt(0);
        if (c0 == '/' || trimmed.startsWith("DM_") || trimmed.startsWith("PN_") || trimmed.startsWith("NX_")) return s;
        if (hasCyrillic(trimmed)) return s;

        String hit = M.get(trimmed);
        if (hit != null) return preserveEdgeSpaces(s, trimmed, hit);

        // Status dot or warning prefix
        if (trimmed.startsWith("●  ")) {
            String rest = trimmed.substring(3);
            String tr = ts(rest);
            if (!tr.equals(rest)) return preserveEdgeSpaces(s, trimmed, "●  " + tr);
        }
        if (trimmed.startsWith("!  ")) {
            String rest = trimmed.substring(3);
            String tr = ts(rest);
            if (!tr.equals(rest)) return preserveEdgeSpaces(s, trimmed, "!  " + tr);
        }

        // Dynamic patterns
        Matcher m;
        if ((m = P_DEFAULT_PAR.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "По умолчанию (" + ts(m.group(1)) + ")");
        if ((m = P_GAME_DEF_PAR.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "По умолчанию игры (" + ts(m.group(1)) + ")");
        if ((m = P_GAME_DEF_DOT.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "По умолчанию игры · " + ts(m.group(1)));
        if ((m = P_RECOMMENDED_COLON.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Рекомендуется: " + ts(m.group(1)));
        if ((m = P_AUTO_COLON.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Авто: " + ts(m.group(1)));
        if ((m = P_LINES_COLON.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Строк (" + m.group(1) + "): " + m.group(2));
        if ((m = P_ADV_AREA.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, m.group(1) + " " + ts(m.group(2)) + " (" + m.group(3) + ")");
        if ((m = P_SHOW_N.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Показать (" + m.group(1) + ")");
        if ((m = P_VERSION_X.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Версия " + m.group(1));
        if ((m = P_NEW_IN.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Новое в " + m.group(1));
        if ((m = P_PEANUTS_CRACKED.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Расколото орешков: " + m.group(1));
        if ((m = P_PEANUTS_CRACKED_COLON.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Орешков расколото: " + m.group(1));
        if ((m = P_RESET_FOR.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Сбросить по умолчанию · " + m.group(1));
        if ((m = P_USE_REC_FOR.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Использовать рекомендуемые · " + m.group(1));
        if ((m = P_EXTRA_ENV_FOR.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Доп. переменные среды · " + m.group(1));
        if ((m = P_LOOKING_IN.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Поиск в " + m.group(1) + " папках…");
        if ((m = P_DONE_COLON.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Готово: " + ts(m.group(1)));
        if ((m = P_PREREL_COMMA.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Пре-релиз, " + m.group(1));
        if ((m = P_TURNED_ON_BY.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Включено параметром: " + m.group(1));
        if ((m = P_SUFFIX_DEF.matcher(trimmed)).matches()) {
            String base = ts(m.group(1));
            String tag = m.group(2);
            String rtag = "default".equals(tag) ? "по умолчанию" : "yours".equals(tag) ? "ваш выбор" : "авто";
            return preserveEdgeSpaces(s, trimmed, base + " (" + rtag + ")");
        }
        if ((m = P_SET.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Задано: " + m.group(1));
        if ((m = P_SWITCHES.matcher(trimmed)).matches()) {
            String kind = "on".equals(m.group(2)) ? "вкл." : "задано";
            String tail = m.group(3);
            String trTail = tail.isEmpty() ? "" : (". For testing".equals(tail) ? ". Для тестов" : tail);
            return preserveEdgeSpaces(s, trimmed, "Переключателей (" + kind + "): " + m.group(1) + trTail);
        }
        if ((m = P_ALL_ADV.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Все " + m.group(1) + " в «Для разработчиков»");
        if ((m = P_GAMES.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, pluralGames(Integer.parseInt(m.group(1))));
        if ((m = P_PLAYED_DAYS.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Играли " + m.group(1) + " дн. назад");
        if ((m = P_DOWN_TO.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "До " + m.group(1));
        if ((m = P_HELD_AT.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Удержание: " + m.group(1));
        if ((m = P_GAME_RATE.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Игра: " + m.group(1));
        if ((m = P_GAME_OWN.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Как в игре (" + m.group(1) + ")");
        if ((m = P_UP_TO.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "До " + m.group(1));
        if ((m = P_SECONDS.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, m.group(1) + " сек.");
        if ((m = P_FOR_EVERY.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, ts(m.group(1)) + ", для всех игр");
        if ((m = P_DISPLAY_COLON.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Экран: " + ts(m.group(1)));
        if ((m = P_SWITCH_TO.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Переключиться на " + m.group(1));
        if ((m = P_REMOVE_X.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Удалить " + m.group(1));
        if ((m = P_SEARCH_X.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Поиск: " + ts(m.group(1)));
        if ((m = P_TODAY.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Сегодня " + m.group(1));
        if ((m = P_YESTERDAY.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Вчера " + m.group(1));
        if ((m = P_PLAYED_ON.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Запуск: " + m.group(1));
        if ((m = P_YOU_PLAYED.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Вы играли " + m.group(1));
        if ((m = P_TRY_IF.matcher(trimmed)).matches()) return preserveEdgeSpaces(s, trimmed, "Попробуйте, если " + m.group(1));
        if ((m = P_N_OF_M.matcher(trimmed)).matches()) {
            String tail = m.group(3);
            if (tail.isEmpty() || tail.startsWith(" ")) return preserveEdgeSpaces(s, trimmed, m.group(1) + " из " + m.group(2) + (tail.isEmpty() ? "" : " " + ts(tail.trim())));
        }
        return s;
    }

    /** Translates a CharSequence, preserving PUi.joined() ReplacementSpans when present. */
    public static CharSequence t(CharSequence cs) {
        if (cs == null || cs.length() == 0) return cs;
        if (!(cs instanceof Spanned)) return ts(cs.toString());
        Spanned sp = (Spanned) cs;
        ReplacementSpan[] bars = sp.getSpans(0, sp.length(), ReplacementSpan.class);
        if (bars == null || bars.length == 0) {
            String orig = cs.toString();
            String tr = ts(orig);
            return tr.equals(orig) ? cs : tr;
        }
        // Translate text segments between ReplacementSpans without losing bar dividers
        SpannableStringBuilder out = new SpannableStringBuilder(sp);
        int end = out.length();
        // Collect span boundaries sorted by start
        int[] starts = new int[bars.length];
        int[] ends = new int[bars.length];
        for (int i = 0; i < bars.length; i++) {
            starts[i] = out.getSpanStart(bars[i]);
            ends[i] = out.getSpanEnd(bars[i]);
        }
        // Sort ascending by start
        for (int i = 1; i < starts.length; i++) {
            int ks = starts[i], ke = ends[i], j = i - 1;
            while (j >= 0 && starts[j] > ks) { starts[j + 1] = starts[j]; ends[j + 1] = ends[j]; j--; }
            starts[j + 1] = ks; ends[j + 1] = ke;
        }
        // Replace segments from right to left so indices stay valid
        int segEnd = end;
        for (int i = starts.length - 1; i >= 0; i--) {
            replaceSeg(out, ends[i], segEnd);
            segEnd = starts[i];
        }
        replaceSeg(out, 0, segEnd);
        return out;
    }

    private static void replaceSeg(SpannableStringBuilder sb, int a, int b) {
        if (b <= a) return;
        String orig = sb.subSequence(a, b).toString();
        String tr = ts(orig);
        if (!tr.equals(orig)) sb.replace(a, b, tr);
    }

    public static CharSequence[] ta(CharSequence[] items) {
        if (items == null) return null;
        CharSequence[] out = new CharSequence[items.length];
        for (int i = 0; i < items.length; i++) out[i] = t(items[i]);
        return out;
    }

    public static String[] tas(String[] items) {
        if (items == null) return null;
        String[] out = new String[items.length];
        for (int i = 0; i < items.length; i++) out[i] = ts(items[i]);
        return out;
    }

    /** Returns the original untranslated text of a TextView if Ru translated it, otherwise its current text. */
    public static CharSequence orig(TextView tv) {
        if (tv == null) return null;
        CharSequence cur = tv.getText();
        CharSequence last = LAST_TEXT.get(tv);
        if (cur != null && cur == last) {
            CharSequence o = ORIG_TEXT.get(tv);
            if (o != null) return o;
        }
        return cur;
    }

    /** Recursively translates visible TextView / Button / EditText hints in a view hierarchy. */
    public static void apply(View root) {
        if (root == null) return;
        if (root instanceof TextView) {
            TextView tv = (TextView) root;
            if (!(tv instanceof EditText)) {
                CharSequence cur = tv.getText();
                if (cur != null && cur.length() > 0 && cur != LAST_TEXT.get(tv)) {
                    CharSequence tr = t(cur);
                    if (!tr.toString().equals(cur.toString())) {
                        ORIG_TEXT.put(tv, cur);
                        LAST_TEXT.put(tv, tr);
                        tv.setText(tr);
                    } else {
                        ORIG_TEXT.remove(tv);
                        LAST_TEXT.put(tv, cur);
                    }
                }
            }
            CharSequence hint = tv.getHint();
            if (hint != null && hint.length() > 0 && hint != LAST_HINT.get(tv)) {
                CharSequence tr = t(hint);
                if (!tr.toString().equals(hint.toString())) {
                    LAST_HINT.put(tv, tr);
                    tv.setHint(tr);
                } else {
                    LAST_HINT.put(tv, hint);
                }
            }
        }
        if (root instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) root;
            for (int i = 0, n = g.getChildCount(); i < n; i++) apply(g.getChildAt(i));
        }
    }

    /** Attaches a lightweight post-layout Russian pass to launcher activities (skipped on GameActivity to keep 0 gameplay overhead). */
    public static void attach(Activity a) {
        if (a == null || a instanceof dev.peanuts.app.GameActivity) return;
        if (a.getWindow() == null) return;
        View decor = a.getWindow().getDecorView();
        if (decor == null) return;
        if (Boolean.TRUE.equals(ATTACHED.get(decor))) { apply(decor); return; }
        ATTACHED.put(decor, Boolean.TRUE);
        ViewTreeObserver vto = decor.getViewTreeObserver();
        if (vto != null && vto.isAlive()) {
            vto.addOnGlobalLayoutListener(() -> apply(decor));
        }
        decor.post(() -> apply(decor));
    }

    private static boolean hasCyrillic(String s) {
        for (int i = 0, n = s.length(); i < n; i++) {
            char c = s.charAt(i);
            if (c >= '\u0400' && c <= '\u04FF') return true;
        }
        return false;
    }

    private static String preserveEdgeSpaces(String raw, String trimmed, String tr) {
        if (raw.length() == trimmed.length()) return tr;
        int lead = raw.indexOf(trimmed);
        if (lead < 0) return tr;
        return raw.substring(0, lead) + tr + raw.substring(lead + trimmed.length());
    }

    private static String pluralGames(int n) {
        int m10 = n % 10, m100 = n % 100;
        if (m10 == 1 && m100 != 11) return n + " игра";
        if (m10 >= 2 && m10 <= 4 && (m100 < 12 || m100 > 14)) return n + " игры";
        return n + " игр";
    }
}
