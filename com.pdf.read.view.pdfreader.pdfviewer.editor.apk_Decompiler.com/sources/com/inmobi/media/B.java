package com.inmobi.media;

import android.graphics.RectF;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class B {
    public final RectF a;

    /* renamed from: b  reason: collision with root package name */
    public final RectF f4331b;
    public final RectF c;
    public final RectF d;

    public B(RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4) {
        this.a = rectF;
        this.f4331b = rectF2;
        this.c = rectF3;
        this.d = rectF4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b2 = (B) obj;
        return C8255OooO0o0.OooO0o(this.a, b2.a) && C8255OooO0o0.OooO0o(this.f4331b, b2.f4331b) && C8255OooO0o0.OooO0o(this.c, b2.c) && C8255OooO0o0.OooO0o(this.d, b2.d);
    }

    public final int hashCode() {
        RectF rectF = this.a;
        int i = 0;
        int hashCode = (rectF == null ? 0 : rectF.hashCode()) * 31;
        RectF rectF2 = this.f4331b;
        int hashCode2 = (hashCode + (rectF2 == null ? 0 : rectF2.hashCode())) * 31;
        RectF rectF3 = this.c;
        int hashCode3 = (hashCode2 + (rectF3 == null ? 0 : rectF3.hashCode())) * 31;
        RectF rectF4 = this.d;
        if (rectF4 != null) {
            i = rectF4.hashCode();
        }
        return hashCode3 + i;
    }

    public final String toString() {
        return "CurvedEdges(topLeft=" + this.a + ", topRight=" + this.f4331b + ", bottomLeft=" + this.c + ", bottomRight=" + this.d + ')';
    }
}
