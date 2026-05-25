package com.soebes.tools;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class DateDifferenceExample {

    public static final long MILLIS_PER_SECOND = 1000;

    public static final long SECONDS_PER_MINUTE = 60;

    public static final long MINUTES_PER_HOUR = 60;

    public static final long SECONDS_PER_HOUR = 3600;

    public static final long SECONDS_PER_DAY = 86400;

    public static final long DAYS_PER_YEAR = 365;

    public static final long DAYS_PER_MONTH = 30;

    public static final long HOURS_PER_DAY = 24;

    public static final long MINUTES_PER_DAY = 1440;

    public static Date parseDate(String dateStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Dates {

        YEARS(DAYS_PER_YEAR * HOURS_PER_DAY * SECONDS_PER_DAY * MILLIS_PER_SECOND),
        MONTHS(DAYS_PER_MONTH * HOURS_PER_DAY * SECONDS_PER_DAY * MILLIS_PER_SECOND),
        DAYS(SECONDS_PER_DAY * MILLIS_PER_SECOND),
        HOURS(SECONDS_PER_HOUR * MILLIS_PER_SECOND),
        MINUTES(SECONDS_PER_MINUTE * MILLIS_PER_SECOND),
        SECONDS(MILLIS_PER_SECOND);

        private long divider;

        Dates(long divider) {
            this.divider = divider;
        }

        public long getDivider() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static void delta(String startDate, String endDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void diff() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
