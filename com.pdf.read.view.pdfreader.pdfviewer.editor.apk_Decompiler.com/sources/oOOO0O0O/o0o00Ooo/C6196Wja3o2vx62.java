package oOOO0O0O.o0o00ooO;

import com.google.type.CalendarPeriod;
import com.google.type.DayOfWeek;
import oOOO0O0O.o0o00oo0.C6142OoooO0;

/* renamed from: oOOO0O0O.o0o00ooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6196Wja3o2vx62 implements C6142OoooO0 {
    public static final C6196Wja3o2vx62 Wja3o2vx62 = new C6196Wja3o2vx62(0);
    public static final C6196Wja3o2vx62 eyd3OXAZgV = new C6196Wja3o2vx62(1);
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C6196Wja3o2vx62(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final boolean isInRange(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return CalendarPeriod.forNumber(i) != null;
            default:
                return DayOfWeek.forNumber(i) != null;
        }
    }
}
