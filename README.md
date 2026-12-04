# Dashboard — расписание 11А

Нативный Android App Widget на Java для Android 8.0+ (включая Android 13 / One UI 5.1).

## Проект CodeAssist
- Project name: Dashboard
- Package / namespace: com.radie.schooltimetable
- Language: Java
- Minimum SDK: API 26
- Target SDK: API 35 или 36

## Файлы
Код виджета: `app/src/main/java/com/radie/schooltimetable/ScheduleWidgetProvider.java`.
Остальные XML-файлы лежат в `app/src/main/res/`, манифест — в `app/src/main/AndroidManifest.xml`.

## Установка
1. Открой проект в CodeAssist и собери APK.
2. Установи APK на Samsung.
3. На главном экране зажми пустое место → Виджеты → Dashboard / Расписание 11А.
4. Добавь виджет и при необходимости измени его размер до 2×2.

## Редактирование расписания
В Java-файле отредактируй массивы SUBJECTS и ROOMS. Порядок дней: понедельник–пятница. Время уроков — массив TIMES.

## Важно
Расписание переписано с присланных фотографий; сокращения сохранены максимально близко к оригиналу. Некоторые мелкие подписи на фото могут требовать ручной проверки. Android управляет фактическим интервалом фонового обновления и может обновлять виджет реже заданных 30 минут.