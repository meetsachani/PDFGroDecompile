package oOOO0O0O.o0oo0ooo;

import com.itextpdf.text.TabStop$Alignment;

/* renamed from: oOOO0O0O.o0oo0ooo.OooOo00  reason: case insensitive filesystem */
public final class C6658OooOo00 {
    public float HISPj7KHQ7;
    public TabStop$Alignment Wja3o2vx62;
    public char eyd3OXAZgV;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0oo0ooo.OooOo00, java.lang.Object] */
    public static C6658OooOo00 Wja3o2vx62(float f, float f2) {
        float round = ((float) Math.round(f * 1000.0f)) / 1000.0f;
        float round2 = ((float) Math.round(f2 * 1000.0f)) / 1000.0f;
        float f3 = (round + round2) - (round % round2);
        TabStop$Alignment tabStop$Alignment = TabStop$Alignment.LEFT;
        ? obj = new Object();
        obj.HISPj7KHQ7 = f3;
        obj.Wja3o2vx62 = tabStop$Alignment;
        obj.eyd3OXAZgV = '.';
        return obj;
    }

    public final float HISPj7KHQ7(float f, float f2, float f3) {
        float f4;
        float f5 = this.HISPj7KHQ7;
        float f6 = f2 - f;
        int i = C6656OooOOoo.HISPj7KHQ7[this.Wja3o2vx62.ordinal()];
        if (i == 1) {
            f4 = this.HISPj7KHQ7;
            if (f + f6 >= f4) {
                return f;
            }
        } else if (i == 2) {
            f6 /= 2.0f;
            f4 = this.HISPj7KHQ7;
            if (f + f6 >= f4) {
                return f;
            }
        } else if (i != 3) {
            return f5;
        } else {
            if (!Float.isNaN(f3)) {
                float f7 = this.HISPj7KHQ7;
                return f3 < f7 ? f7 - (f3 - f) : f;
            }
            f4 = this.HISPj7KHQ7;
            if (f + f6 >= f4) {
                return f;
            }
        }
        return f4 - f6;
    }
}
