package oOOO0O0O.o0O000o;

import java.util.Calendar;

/* renamed from: oOOO0O0O.o0O000o.OooO0Oo  reason: case insensitive filesystem */
public final class C3583OooO0Oo implements C3591Wja3o2vx62 {
    private final int a;

    public C3583OooO0Oo(int i) {
        this.a = i;
    }

    public final void HISPj7KHQ7(StringBuffer stringBuffer, int i) {
        if (i < 100) {
            stringBuffer.append((char) ((i / 10) + 48));
            stringBuffer.append((char) ((i % 10) + 48));
            return;
        }
        stringBuffer.append(Integer.toString(i));
    }

    public final void Wja3o2vx62(Calendar calendar, StringBuffer stringBuffer) {
        HISPj7KHQ7(stringBuffer, calendar.get(this.a));
    }

    public final int a() {
        return 2;
    }
}
