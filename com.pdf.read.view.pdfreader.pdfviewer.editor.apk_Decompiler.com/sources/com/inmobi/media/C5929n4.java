package com.inmobi.media;

import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.n4  reason: case insensitive filesystem */
public final class C5929n4 {
    public final float a;

    /* renamed from: b  reason: collision with root package name */
    public final C5944o4 f4541b;
    public final ArrayList c;

    public C5929n4(float f, C5944o4 o4Var, ArrayList arrayList) {
        this.a = f;
        this.f4541b = o4Var;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5929n4)) {
            return false;
        }
        C5929n4 n4Var = (C5929n4) obj;
        return Float.compare(this.a, n4Var.a) == 0 && C8255OooO0o0.OooO0o(this.f4541b, n4Var.f4541b) && C8255OooO0o0.OooO0o(this.c, n4Var.c);
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.a) * 31;
        C5944o4 o4Var = this.f4541b;
        int i = 0;
        int hashCode2 = (hashCode + (o4Var == null ? 0 : o4Var.hashCode())) * 31;
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            i = arrayList.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        return "ExposureMetrics(exposedPercentage=" + this.a + ", visibleRectangle=" + this.f4541b + ", occlusionRectangles=" + this.c + ')';
    }
}
