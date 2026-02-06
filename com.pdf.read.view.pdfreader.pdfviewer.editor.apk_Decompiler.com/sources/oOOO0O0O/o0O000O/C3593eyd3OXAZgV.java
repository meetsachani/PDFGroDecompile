package oOOO0O0O.o0O000o;

import java.util.Calendar;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O000o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3593eyd3OXAZgV implements C3591Wja3o2vx62 {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4099b;

    public C3593eyd3OXAZgV(int i, int i2) {
        if (i2 >= 3) {
            this.a = i;
            this.f4099b = i2;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void HISPj7KHQ7(StringBuffer stringBuffer, int i) {
        int i2;
        if (i < 100) {
            int i3 = this.f4099b;
            while (true) {
                i3--;
                if (i3 >= 2) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append((char) ((i / 10) + 48));
                    stringBuffer.append((char) ((i % 10) + 48));
                    return;
                }
            }
        } else {
            if (i < 1000) {
                i2 = 3;
            } else if (i > -1) {
                i2 = Integer.toString(i).length();
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO(i, "Negative values should not be possible").toString());
            }
            int i4 = this.f4099b;
            while (true) {
                i4--;
                if (i4 >= i2) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append(Integer.toString(i));
                    return;
                }
            }
        }
    }

    public final void Wja3o2vx62(Calendar calendar, StringBuffer stringBuffer) {
        HISPj7KHQ7(stringBuffer, calendar.get(this.a));
    }

    public final int a() {
        return 4;
    }
}
