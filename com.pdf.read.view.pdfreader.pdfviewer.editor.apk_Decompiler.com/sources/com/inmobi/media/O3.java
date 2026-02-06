package com.inmobi.media;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class O3 {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4397b;
    public final float c;

    public O3(int i, float f, int i2) {
        this.a = i;
        this.f4397b = i2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O3)) {
            return false;
        }
        O3 o3 = (O3) obj;
        return this.a == o3.a && this.f4397b == o3.f4397b && Float.compare(this.c, o3.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + C0810OooO0o.Wja3o2vx62(this.f4397b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayProperties(width=");
        sb.append(this.a);
        sb.append(", height=");
        sb.append(this.f4397b);
        sb.append(", density=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.c, ')');
    }
}
