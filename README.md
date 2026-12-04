# Dashboard — расписание 11А

Нативный Android App Widget на Java для Android 8.0+ (включая Android 13 / One UI 5.1).

## Проект
- Название: Dashboard
- Package / namespace: com.radie.schooltimetable
- Язык: Java
- Minimum SDK: API 26
- Target SDK: API 35
- GitHub: https://github.com/radie01/Dashboard-

## Как открыть в CodeAssist
1. Открой CodeAssist и перейди во вкладку «Исходный код» (Source Control).
2. Войди в GitHub через экран Accounts / Sign in.
3. Открой Clone и вставь URL: https://github.com/radie01/Dashboard-.git
4. После клонирования открой проект Dashboard. Если CodeAssist предложит импорт Gradle-проекта — подтверди импорт.
5. Собери APK кнопкой Build/Run и установи его на телефон.

CodeAssist поддерживает Git clone, commit и push. Вкладка GitHub/Version Control также позволяет управлять удалёнными репозиториями.

## Структура
- Java: `app/src/main/java/com/radie/schooltimetable/ScheduleWidgetProvider.java`
- XML-виджет: `app/src/main/res/layout/widget_schedule.xml`
- Описание виджета: `app/src/main/res/xml/schedule_widget_info.xml`
- Манифест: `app/src/main/AndroidManifest.xml`
- Конфигурация проекта: `settings.gradle`, `build.gradle`, `app/build.gradle`

## Добавление виджета
После установки APK: удерживай пустое место на главном экране Samsung → «Виджеты» → Dashboard / Расписание 11А → добавь и измени размер на 2×2.

## Редактирование расписания
В Java-файле отредактируй массивы SUBJECTS (предметы) и ROOMS (кабинеты). Порядок дней: понедельник–пятница. Время задаётся массивом TIMES.

## Примечание
Расписание переписано с присланных фотографий; сокращения сохранены близко к оригиналу. Некоторые мелкие подписи могут требовать ручной проверки. Android сам управляет фактическим интервалом фонового обновления и может обновлять виджет реже заданных 30 минут.
