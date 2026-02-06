package com.inmobi.media;

import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.lc  reason: case insensitive filesystem */
public final class C5907lc {
    public final boolean a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4529b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final List f;
    public final double g;

    public C5907lc(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List list, double d2) {
        C8255OooO0o0.OooOOO0(list, "priorityEventsList");
        this.a = z;
        this.f4529b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = list;
        this.g = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5907lc)) {
            return false;
        }
        C5907lc lcVar = (C5907lc) obj;
        return this.a == lcVar.a && this.f4529b == lcVar.f4529b && this.c == lcVar.c && this.d == lcVar.d && this.e == lcVar.e && C8255OooO0o0.OooO0o(this.f, lcVar.f) && Double.compare(this.g, lcVar.g) == 0;
    }

    public final int hashCode() {
        boolean z = this.a;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (z ? 1 : 0) * true;
        boolean z3 = this.f4529b;
        if (z3) {
            z3 = true;
        }
        int i2 = (i + (z3 ? 1 : 0)) * 31;
        boolean z4 = this.c;
        if (z4) {
            z4 = true;
        }
        int i3 = (i2 + (z4 ? 1 : 0)) * 31;
        boolean z5 = this.d;
        if (z5) {
            z5 = true;
        }
        int i4 = (i3 + (z5 ? 1 : 0)) * 31;
        boolean z6 = this.e;
        if (!z6) {
            z2 = z6;
        }
        return Double.hashCode(this.g) + C0810OooO0o.BsUTWEAMAI((i4 + (z2 ? 1 : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        return "TelemetryConfigMetaData(isTelemetryEnabled=" + this.a + ", isImageEnabled=" + this.f4529b + ", isGIFEnabled=" + this.c + ", isVideoEnabled=" + this.d + ", isGeneralEventsDisabled=" + this.e + ", priorityEventsList=" + this.f + ", samplingFactor=" + this.g + ')';
    }
}
