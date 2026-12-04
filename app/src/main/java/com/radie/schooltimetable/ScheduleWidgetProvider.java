package com.radie.schooltimetable;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class ScheduleWidgetProvider extends AppWidgetProvider {
    private static final String[] TIMES = {
        "08:20–08:55", "09:00–09:35", "09:50–10:25", "10:40–11:15",
        "11:30–12:05", "12:10–12:45", "12:50–13:25", "13:30–14:00"
    };

    // Порядок: понедельник, вторник, среда, четверг, пятница.
    private static final String[][] SUBJECTS = {
        {"РоВ", "Рус.яз.", "Литерат.", "Физ-ра", "Физ-ра", "Общ.пр/англ.б", "Алг.пр/биол.пр", "Информ.доп."},
        {"Обществ.пр/общ.б.", "История", "Анг.яз.", "Информ.", "Биол.б/право", "Обществ.пр/биол.пр.", "Алг.пр/алг.б.", "Физика доп."},
        {"Рус.яз.", "Физика", "Географ.", "Литерат.", "Анг.яз.", "Геометр.пр/геометр.б", "Обществ.доп.", ""},
        {"История", "Физика", "Алгеб.пр/статист.б", "Обществ.пр/биол.пр", "Алгеб.пр/химия пр", "Геом.пр/химия пр", "История доп.", ""},
        {"Культ.речи", "Литерат.", "Анг.яз.", "Хим.б/общест.б.", "Геомет.пр/алгеб.б.", "Статист.пр/хим.пр.", "Математ.доп.", ""}
    };

    private static final String[][] ROOMS = {
        {"25/29", "11", "11", "с/зал", "с/зал", "33/12", "15/12", "12"},
        {"25/29", "25", "27", "12", "33/29", "25/26", "15/12", "15"},
        {"11", "17", "30", "11", "31", "15/12", "29", ""},
        {"16", "17", "15/12", "29/26", "15/33", "15/33", "29", ""},
        {"11", "11", "16", "33/29", "15/12", "15/33", "15", ""}
    };

    private static final String[] DAY_NAMES = {
        "ВОСКРЕСЕНЬЕ", "ПОНЕДЕЛЬНИК", "ВТОРНИК", "СРЕДА",
        "ЧЕТВЕРГ", "ПЯТНИЦА", "СУББОТА"
    };

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        for (int id : ids) updateWidget(context, manager, id);
    }

    private void updateWidget(Context context, AppWidgetManager manager, int id) {
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_schedule);
        Calendar cal = Calendar.getInstance();
        int day = cal.get(Calendar.DAY_OF_WEEK);
        String date = new SimpleDateFormat("dd.MM", Locale.getDefault()).format(new Date());

        int index = day - Calendar.MONDAY;
        if (index >= 0 && index < 5) {
            views.setTextViewText(R.id.widget_day, DAY_NAMES[index + 1] + " · " + date);
            for (int i = 0; i < 8; i++) {
                String subject = SUBJECTS[index][i];
                String room = ROOMS[index][i];
                String text = subject.isEmpty() ? "" :
                    (i + 1) + "  " + TIMES[i] + "  " + subject +
                    (room.isEmpty() ? "" : " · " + room);
                views.setTextViewText(rowId(i), text);
            }
        } else {
            views.setTextViewText(R.id.widget_day, "ВЫХОДНОЙ · " + date);
            for (int i = 0; i < 8; i++) views.setTextViewText(rowId(i), "");
        }

        Intent refresh = new Intent(context, ScheduleWidgetProvider.class);
        refresh.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
        refresh.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, new int[]{id});
        PendingIntent pi = PendingIntent.getBroadcast(context, id, refresh,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.widget_root, pi);
        manager.updateAppWidget(id, views);
    }

    private int rowId(int i) {
        switch (i) {
            case 0: return R.id.lesson_1;
            case 1: return R.id.lesson_2;
            case 2: return R.id.lesson_3;
            case 3: return R.id.lesson_4;
            case 4: return R.id.lesson_5;
            case 5: return R.id.lesson_6;
            case 6: return R.id.lesson_7;
            default: return R.id.lesson_8;
        }
    }
}