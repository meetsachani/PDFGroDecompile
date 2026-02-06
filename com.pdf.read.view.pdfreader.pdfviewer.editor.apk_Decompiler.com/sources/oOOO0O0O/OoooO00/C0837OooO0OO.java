package oOOO0O0O.Ooooo00;

import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.Ooooo00.OooO0OO  reason: case insensitive filesystem */
public final class C0837OooO0OO implements C0842OooO0oo {
    private final float a;

    /* renamed from: b  reason: collision with root package name */
    private final float f3632b = 0.0f;
    private final float c;
    private final float d;

    public C0837OooO0OO(float f, float f2) {
        this.a = f;
        this.c = f2;
        this.d = 1.0f;
    }

    public static float Wja3o2vx62(float f, float f2, float f3) {
        float f4 = (float) 3;
        float f5 = ((float) 1) - f3;
        return (f3 * f3 * f3) + (f4 * f2 * f5 * f3 * f3) + (f * f4 * f5 * f5 * f3);
    }

    public final float HISPj7KHQ7(float f) {
        float f2 = 0.0f;
        if (f > 0.0f) {
            float f3 = 1.0f;
            if (f < 1.0f) {
                while (true) {
                    float f4 = (f2 + f3) / ((float) 2);
                    float Wja3o2vx62 = Wja3o2vx62(this.a, this.c, f4);
                    if (Math.abs(f - Wja3o2vx62) < 0.001f) {
                        return Wja3o2vx62(this.f3632b, this.d, f4);
                    }
                    if (Wja3o2vx62 < f) {
                        f2 = f4;
                    } else {
                        f3 = f4;
                    }
                }
            }
        }
        return f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0837OooO0OO) {
            C0837OooO0OO oooO0OO = (C0837OooO0OO) obj;
            return this.a == oooO0OO.a && this.f3632b == oooO0OO.f3632b && this.c == oooO0OO.c && this.d == oooO0OO.d;
        }
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + C0810OooO0o.HISPj7KHQ7(this.c, C0810OooO0o.HISPj7KHQ7(this.f3632b, Float.hashCode(this.a) * 31, 31), 31);
    }
}
