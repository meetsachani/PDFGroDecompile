package oOOO0O0O.o0O000o;

import java.util.Calendar;

/* renamed from: oOOO0O0O.o0O000o.OooO0o0  reason: case insensitive filesystem */
public final class C3584OooO0o0 implements C3591Wja3o2vx62 {
    private final int a;

    public C3584OooO0o0(int i) {
        this.a = i;
    }

    public final void HISPj7KHQ7(StringBuffer stringBuffer, int i) {
        if (i >= 10) {
            if (i < 100) {
                stringBuffer.append((char) ((i / 10) + 48));
                i %= 10;
            } else {
                stringBuffer.append(Integer.toString(i));
                return;
            }
        }
        stringBuffer.append((char) (i + 48));
    }

    public final void Wja3o2vx62(Calendar calendar, StringBuffer stringBuffer) {
        HISPj7KHQ7(stringBuffer, calendar.get(this.a));
    }

    public final int a() {
        return 4;
    }
}
