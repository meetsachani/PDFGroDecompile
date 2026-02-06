package oOOO0O0O.o0O000o;

import java.util.Calendar;

/* renamed from: oOOO0O0O.o0O000o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3589R7N8DF4OVS implements C3581DxDJysLV5r {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final String[] f4096b;

    public C3589R7N8DF4OVS(int i, String[] strArr) {
        this.a = i;
        this.f4096b = strArr;
    }

    public final void Wja3o2vx62(Calendar calendar, StringBuffer stringBuffer) {
        stringBuffer.append(this.f4096b[calendar.get(this.a)]);
    }

    public final int a() {
        int length = this.f4096b.length;
        int i = 0;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            int length2 = this.f4096b[length].length();
            if (length2 > i) {
                i = length2;
            }
        }
    }
}
