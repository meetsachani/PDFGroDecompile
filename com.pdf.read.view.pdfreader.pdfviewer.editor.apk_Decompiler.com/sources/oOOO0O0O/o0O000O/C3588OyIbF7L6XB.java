package oOOO0O0O.o0O000o;

import java.util.Calendar;

/* renamed from: oOOO0O0O.o0O000o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3588OyIbF7L6XB implements C3581DxDJysLV5r {
    public static final C3588OyIbF7L6XB Wja3o2vx62 = new C3588OyIbF7L6XB(true);
    public static final C3588OyIbF7L6XB eyd3OXAZgV = new C3588OyIbF7L6XB(false);
    public final boolean HISPj7KHQ7;

    public C3588OyIbF7L6XB(boolean z) {
        this.HISPj7KHQ7 = z;
    }

    public final void Wja3o2vx62(Calendar calendar, StringBuffer stringBuffer) {
        int i = calendar.get(16) + calendar.get(15);
        if (i < 0) {
            stringBuffer.append('-');
            i = -i;
        } else {
            stringBuffer.append('+');
        }
        int i2 = i / 3600000;
        stringBuffer.append((char) ((i2 / 10) + 48));
        stringBuffer.append((char) ((i2 % 10) + 48));
        if (this.HISPj7KHQ7) {
            stringBuffer.append(':');
        }
        int i3 = (i / 60000) - (i2 * 60);
        stringBuffer.append((char) ((i3 / 10) + 48));
        stringBuffer.append((char) ((i3 % 10) + 48));
    }

    public final int a() {
        return 5;
    }
}
