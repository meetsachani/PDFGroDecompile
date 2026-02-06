package oOOO0O0O.o0ooo0oo;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import oOOO0O0O.o00oo000.OooO0O0;

/* renamed from: oOOO0O0O.o0ooo0oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C6843OyIbF7L6XB implements Comparable {
    private int day = 0;
    private boolean hasDate = false;
    private boolean hasTime = false;
    private boolean hasTimeZone = false;
    private int hour = 0;
    private int minute = 0;
    private int month = 0;
    private int nanoSeconds;
    private int second = 0;
    private TimeZone timeZone = null;
    private int year = 0;

    public C6843OyIbF7L6XB() {
    }

    public final int BsUTWEAMAI() {
        return this.month;
    }

    public final int DxDJysLV5r() {
        return this.minute;
    }

    public final GregorianCalendar HISPj7KHQ7() {
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        if (this.hasTimeZone) {
            gregorianCalendar.setTimeZone(this.timeZone);
        }
        gregorianCalendar.set(1, this.year);
        gregorianCalendar.set(2, this.month - 1);
        gregorianCalendar.set(5, this.day);
        gregorianCalendar.set(11, this.hour);
        gregorianCalendar.set(12, this.minute);
        gregorianCalendar.set(13, this.second);
        gregorianCalendar.set(14, this.nanoSeconds / 1000000);
        return gregorianCalendar;
    }

    public final void OooO(int i) {
        this.second = Math.min(Math.abs(i), 59);
        this.hasTime = true;
    }

    public final boolean OooO00o() {
        return this.hasDate;
    }

    public final boolean OooO0O0() {
        return this.hasTime;
    }

    public final boolean OooO0OO() {
        return this.hasTimeZone;
    }

    public final void OooO0Oo(int i) {
        if (i < 1) {
            this.day = 1;
        } else if (i > 31) {
            this.day = 31;
        } else {
            this.day = i;
        }
        this.hasDate = true;
    }

    public final void OooO0o(int i) {
        this.minute = Math.min(Math.abs(i), 59);
        this.hasTime = true;
    }

    public final void OooO0o0(int i) {
        this.hour = Math.min(Math.abs(i), 23);
        this.hasTime = true;
    }

    public final void OooO0oO(int i) {
        if (i < 1) {
            this.month = 1;
        } else if (i > 12) {
            this.month = 12;
        } else {
            this.month = i;
        }
        this.hasDate = true;
    }

    public final void OooO0oo(int i) {
        this.nanoSeconds = i;
        this.hasTime = true;
    }

    public final void OooOO0(SimpleTimeZone simpleTimeZone) {
        this.timeZone = simpleTimeZone;
        this.hasTime = true;
        this.hasTimeZone = true;
    }

    public final void OooOO0O(int i) {
        this.year = Math.min(Math.abs(i), 9999);
        this.hasDate = true;
    }

    public final int OyIbF7L6XB() {
        return this.year;
    }

    public final int R7N8DF4OVS() {
        return this.nanoSeconds;
    }

    public final TimeZone SJowARcXwM() {
        return this.timeZone;
    }

    public final int Wja3o2vx62() {
        return this.day;
    }

    public final int cWbN6pumKk() {
        return this.second;
    }

    public final int compareTo(Object obj) {
        C6843OyIbF7L6XB oyIbF7L6XB = (C6843OyIbF7L6XB) obj;
        long timeInMillis = HISPj7KHQ7().getTimeInMillis() - oyIbF7L6XB.HISPj7KHQ7().getTimeInMillis();
        return (int) (timeInMillis != 0 ? Math.signum((float) timeInMillis) : Math.signum((float) ((long) (this.nanoSeconds - oyIbF7L6XB.nanoSeconds))));
    }

    public final int eyd3OXAZgV() {
        return this.hour;
    }

    public final String toString() {
        return OooO0O0.OooOoO0(this);
    }

    public C6843OyIbF7L6XB(Calendar calendar) {
        Date time = calendar.getTime();
        TimeZone timeZone2 = calendar.getTimeZone();
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        gregorianCalendar.setTimeZone(timeZone2);
        gregorianCalendar.setTime(time);
        this.year = gregorianCalendar.get(1);
        this.month = gregorianCalendar.get(2) + 1;
        this.day = gregorianCalendar.get(5);
        this.hour = gregorianCalendar.get(11);
        this.minute = gregorianCalendar.get(12);
        this.second = gregorianCalendar.get(13);
        this.nanoSeconds = gregorianCalendar.get(14) * 1000000;
        this.timeZone = gregorianCalendar.getTimeZone();
        this.hasTimeZone = true;
        this.hasTime = true;
        this.hasDate = true;
    }
}
