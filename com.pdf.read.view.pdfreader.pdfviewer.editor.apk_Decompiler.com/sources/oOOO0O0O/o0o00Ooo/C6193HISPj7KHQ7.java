package oOOO0O0O.o0o00ooO;

import com.google.type.CalendarPeriod;
import com.google.type.DayOfWeek;
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

/* renamed from: oOOO0O0O.o0o00ooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6193HISPj7KHQ7 implements C6143OoooO00 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C6193HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final C6132Oooo findValueByNumber(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return CalendarPeriod.forNumber(i);
            default:
                return DayOfWeek.forNumber(i);
        }
    }
}
