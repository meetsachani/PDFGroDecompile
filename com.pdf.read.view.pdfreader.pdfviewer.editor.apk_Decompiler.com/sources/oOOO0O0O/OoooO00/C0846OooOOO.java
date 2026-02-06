package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.SJowARcXwM;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOOO  reason: case insensitive filesystem */
public final class C0846OooOOO implements C0845OooOO0o {
    private final int delay;
    private final int duration;
    private final C0842OooO0oo easing;

    public C0846OooOOO(int i, int i2, C0842OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "easing");
        this.duration = i;
        this.delay = i2;
        this.easing = oooO0oo;
    }

    public final float BsUTWEAMAI(float f, float f2, float f3, long j) {
        long OoooO0O = C6676OooO0o.OoooO0O((j / 1000000) - ((long) this.delay), 0, (long) this.duration);
        int i = this.duration;
        float HISPj7KHQ7 = this.easing.HISPj7KHQ7(C6676OooO0o.Oooo(i == 0 ? 1.0f : ((float) OoooO0O) / ((float) i), 0.0f, 1.0f));
        int i2 = SJowARcXwM.HISPj7KHQ7;
        return (f2 * HISPj7KHQ7) + ((((float) 1) - HISPj7KHQ7) * f);
    }

    public final long DxDJysLV5r(float f, float f2, float f3) {
        return ((long) (this.delay + this.duration)) * 1000000;
    }

    public final float Wja3o2vx62(float f, float f2, float f3, long j) {
        long OoooO0O = C6676OooO0o.OoooO0O((j / 1000000) - ((long) this.delay), 0, (long) this.duration);
        int i = (OoooO0O > 0 ? 1 : (OoooO0O == 0 ? 0 : -1));
        if (i < 0) {
            return 0.0f;
        }
        if (i == 0) {
            return f3;
        }
        return (BsUTWEAMAI(f, f2, f3, OoooO0O * 1000000) - BsUTWEAMAI(f, f2, f3, (OoooO0O - 1) * 1000000)) * 1000.0f;
    }
}
