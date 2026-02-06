package com.inmobi.media;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: com.inmobi.media.o4  reason: case insensitive filesystem */
public final class C5944o4 {
    public final float a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4548b;
    public final int c;
    public final int d;

    public C5944o4(float f, float f2, int i, int i2) {
        this.a = f;
        this.f4548b = f2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5944o4)) {
            return false;
        }
        C5944o4 o4Var = (C5944o4) obj;
        return Float.compare(this.a, o4Var.a) == 0 && Float.compare(this.f4548b, o4Var.f4548b) == 0 && this.c == o4Var.c && this.d == o4Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + C0810OooO0o.Wja3o2vx62(this.c, C0810OooO0o.HISPj7KHQ7(this.f4548b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExposureRectangle(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.f4548b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.d, ')');
    }
}
