package oOOO0O0O.oOo0o0oO;

import io.ktor.util.date.Month;
import io.ktor.util.date.WeekDay;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo0o0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9927Wja3o2vx62 implements Comparable {
    @NotNull
    private static final C9927Wja3o2vx62 START = C9925HISPj7KHQ7.Wja3o2vx62(0L);
    private final int dayOfMonth;
    @NotNull
    private final WeekDay dayOfWeek;
    private final int dayOfYear;
    private final int hours;
    private final int minutes;
    @NotNull
    private final Month month;
    private final int seconds;
    private final long timestamp;
    private final int year;

    public C9927Wja3o2vx62(int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month2, int i6, long j) {
        C8255OooO0o0.OooOOO0(weekDay, "dayOfWeek");
        C8255OooO0o0.OooOOO0(month2, "month");
        this.seconds = i;
        this.minutes = i2;
        this.hours = i3;
        this.dayOfWeek = weekDay;
        this.dayOfMonth = i4;
        this.dayOfYear = i5;
        this.month = month2;
        this.year = i6;
        this.timestamp = j;
    }

    public final long HISPj7KHQ7() {
        return this.timestamp;
    }

    public final int compareTo(Object obj) {
        C9927Wja3o2vx62 wja3o2vx62 = (C9927Wja3o2vx62) obj;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "other");
        return C8255OooO0o0.OooOOoo(this.timestamp, wja3o2vx62.timestamp);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9927Wja3o2vx62)) {
            return false;
        }
        C9927Wja3o2vx62 wja3o2vx62 = (C9927Wja3o2vx62) obj;
        return this.seconds == wja3o2vx62.seconds && this.minutes == wja3o2vx62.minutes && this.hours == wja3o2vx62.hours && this.dayOfWeek == wja3o2vx62.dayOfWeek && this.dayOfMonth == wja3o2vx62.dayOfMonth && this.dayOfYear == wja3o2vx62.dayOfYear && this.month == wja3o2vx62.month && this.year == wja3o2vx62.year && this.timestamp == wja3o2vx62.timestamp;
    }

    public final int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.hours, C0810OooO0o.Wja3o2vx62(this.minutes, Integer.hashCode(this.seconds) * 31, 31), 31);
        int Wja3o2vx622 = C0810OooO0o.Wja3o2vx62(this.dayOfYear, C0810OooO0o.Wja3o2vx62(this.dayOfMonth, (this.dayOfWeek.hashCode() + Wja3o2vx62) * 31, 31), 31);
        return Long.hashCode(this.timestamp) + C0810OooO0o.Wja3o2vx62(this.year, (this.month.hashCode() + Wja3o2vx622) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GMTDate(seconds=");
        sb.append(this.seconds);
        sb.append(", minutes=");
        sb.append(this.minutes);
        sb.append(", hours=");
        sb.append(this.hours);
        sb.append(", dayOfWeek=");
        sb.append(this.dayOfWeek);
        sb.append(", dayOfMonth=");
        sb.append(this.dayOfMonth);
        sb.append(", dayOfYear=");
        sb.append(this.dayOfYear);
        sb.append(", month=");
        sb.append(this.month);
        sb.append(", year=");
        sb.append(this.year);
        sb.append(", timestamp=");
        return C0810OooO0o.OooO(sb, this.timestamp, ')');
    }
}
