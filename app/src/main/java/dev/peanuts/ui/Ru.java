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
