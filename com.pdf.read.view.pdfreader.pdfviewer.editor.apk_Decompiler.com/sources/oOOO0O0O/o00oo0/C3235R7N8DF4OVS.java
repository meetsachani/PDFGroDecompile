package oOOO0O0O.o00oo0;

import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3235R7N8DF4OVS extends C3223OooO0OO {
    public final int OooO0o0(C3312HISPj7KHQ7 hISPj7KHQ7, float f) {
        Float f2;
        if (hISPj7KHQ7.HISPj7KHQ7 == null || hISPj7KHQ7.Wja3o2vx62 == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C3314eyd3OXAZgV eyd3oxazgv = this.eyd3OXAZgV;
        Object obj = hISPj7KHQ7.HISPj7KHQ7;
        if (!(eyd3oxazgv == null || (f2 = hISPj7KHQ7.cWbN6pumKk) == null)) {
            float BsUTWEAMAI = BsUTWEAMAI();
            float f3 = this.Wja3o2vx62;
            Integer num = (Integer) eyd3oxazgv.Wja3o2vx62(hISPj7KHQ7.R7N8DF4OVS, f2.floatValue(), (Integer) obj, (Integer) hISPj7KHQ7.Wja3o2vx62, f, BsUTWEAMAI, f3);
            if (num != null) {
                return num.intValue();
            }
        }
        return C8255OooO0o0.OooOoO0(C3321OyIbF7L6XB.Wja3o2vx62(f, 0.0f, 1.0f), ((Integer) obj).intValue(), ((Integer) hISPj7KHQ7.Wja3o2vx62).intValue());
    }

    public final Object cWbN6pumKk(C3312HISPj7KHQ7 hISPj7KHQ7, float f) {
        return Integer.valueOf(OooO0o0(hISPj7KHQ7, f));
    }
}
