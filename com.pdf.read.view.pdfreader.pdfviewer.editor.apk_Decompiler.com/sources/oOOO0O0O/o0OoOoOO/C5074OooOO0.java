package oOOO0O0O.o0OoOOoO;

import androidx.annotation.Nullable;
import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: oOOO0O0O.o0OoOOoO.OooOO0  reason: case insensitive filesystem */
public final class C5074OooOO0 {
    private static final C5074OooOO0 SYSTEM_TIME_SOURCE = new C5074OooOO0();
    @Nullable
    private final Long fixedTimeMs = null;
    @Nullable
    private final TimeZone fixedTimeZone = null;

    public static C5074OooOO0 Wja3o2vx62() {
        return SYSTEM_TIME_SOURCE;
    }

    public final Calendar HISPj7KHQ7() {
        TimeZone timeZone = this.fixedTimeZone;
        Calendar instance = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.fixedTimeMs;
        if (l != null) {
            instance.setTimeInMillis(l.longValue());
        }
        return instance;
    }
}
