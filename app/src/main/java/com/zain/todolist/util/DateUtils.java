package com.zain.todolist.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class DateUtils {

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    private static final SimpleDateFormat DISPLAY_FORMAT = new SimpleDateFormat("dd MMM, yyyy", Locale.getDefault());
    private static final SimpleDateFormat MONTH_FORMAT = new SimpleDateFormat("MMM", Locale.getDefault());
    private static final SimpleDateFormat DAY_NAME_FORMAT = new SimpleDateFormat("EEE", Locale.getDefault());

    public static String getTodayDate() {
        return DATE_FORMAT.format(Calendar.getInstance().getTime());
    }

    public static String formatForDisplay(String dateStr) {
        try {
            return DISPLAY_FORMAT.format(DATE_FORMAT.parse(dateStr));
        } catch (Exception e) {
            return dateStr;
        }
    }

    public static String getMonthName(Calendar cal) {
        return MONTH_FORMAT.format(cal.getTime());
    }

    public static String getDayName(Calendar cal) {
        return DAY_NAME_FORMAT.format(cal.getTime());
    }

    public static int getDayOfMonth(Calendar cal) {
        return cal.get(Calendar.DAY_OF_MONTH);
    }

    public static String formatDate(Calendar cal) {
        return DATE_FORMAT.format(cal.getTime());
    }

    public static String formatDisplayDate(Calendar cal) {
        return DISPLAY_FORMAT.format(cal.getTime());
    }

    public static Calendar getCalendarForDate(int daysFromToday) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, daysFromToday);
        return cal;
    }
}
