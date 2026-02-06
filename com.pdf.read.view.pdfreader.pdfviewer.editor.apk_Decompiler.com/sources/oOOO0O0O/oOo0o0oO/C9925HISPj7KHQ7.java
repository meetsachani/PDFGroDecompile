package oOOO0O0O.oOo0o0oO;

import io.ktor.util.date.Month;
import io.ktor.util.date.WeekDay;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOo0o0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9925HISPj7KHQ7 {
    private static final TimeZone GMT_TIMEZONE = TimeZone.getTimeZone("GMT");
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    public static final C9927Wja3o2vx62 HISPj7KHQ7(int i, int i2, int i3, int i4, Month month, int i5) {
        C8255OooO0o0.OooOOO0(month, "month");
        Calendar instance = Calendar.getInstance(GMT_TIMEZONE, Locale.ROOT);
        C8255OooO0o0.OooOO0(instance);
        instance.set(1, i5);
        instance.set(2, month.ordinal());
        instance.set(5, i4);
        instance.set(11, i3);
        instance.set(12, i2);
        instance.set(13, i);
        instance.set(14, 0);
        return eyd3OXAZgV(instance, (Long) null);
    }

    public static final C9927Wja3o2vx62 Wja3o2vx62(Long l) {
        Calendar instance = Calendar.getInstance(GMT_TIMEZONE, Locale.ROOT);
        C8255OooO0o0.OooOO0(instance);
        return eyd3OXAZgV(instance, l);
    }

    public static final C9927Wja3o2vx62 eyd3OXAZgV(Calendar calendar, Long l) {
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        int i = calendar.get(16) + calendar.get(15);
        int i2 = calendar.get(13);
        int i3 = calendar.get(12);
        int i4 = calendar.get(11);
        WeekDay.Companion.getClass();
        WeekDay weekDay = WeekDay.values()[(calendar.get(7) + 5) % 7];
        int i5 = calendar.get(5);
        int i6 = calendar.get(6);
        C9923BsUTWEAMAI bsUTWEAMAI = Month.Companion;
        int i7 = calendar.get(2);
        bsUTWEAMAI.getClass();
        return new C9927Wja3o2vx62(i2, i3, i4, weekDay, i5, i6, Month.values()[i7], calendar.get(1), calendar.getTimeInMillis() + ((long) i));
    }
}
